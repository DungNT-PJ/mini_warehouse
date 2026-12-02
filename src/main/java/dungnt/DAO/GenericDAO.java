package dungnt.DAO;

import dungnt.config.DbConnectionProvider;
import dungnt.entity.BaseEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class GenericDAO<T extends BaseEntity<ID>, ID> {

    protected final DbConnectionProvider connectionProvider;

    protected GenericDAO(DbConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    // Thông tin riêng của từng bảng
    protected abstract String tableName();

    protected abstract String idColumn();

    protected abstract String insertSQL();

    protected abstract String updateSQL();

    // Ánh xạ ResultSet thành entity
    protected abstract T mapResultSet(ResultSet rs) throws SQLException;

    // Gán tham số cho câu INSERT
    protected abstract void setInsertParameters(
            PreparedStatement ps, T entity
    ) throws SQLException;

    // Gán tham số cho câu UPDATE
    protected abstract void setUpdateParameters(
            PreparedStatement ps, T entity
    ) throws SQLException;

    // Chuyển ID do database sinh ra về đúng kiểu ID
    protected abstract ID getGeneratedId(ResultSet rs) throws SQLException;


    // 1. Tìm theo ID
    public Optional<T> findById(ID id) {
        String sql = "SELECT * FROM " + tableName()
                + " WHERE " + idColumn() + " = ?";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSet(rs));
                }
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi tìm dữ liệu theo ID", e);
        }
    }
    // 2. Lấy tất cả
    public List<T> findAll() {
        String sql = "SELECT * FROM " + tableName();
        List<T> result = new ArrayList<>();

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(mapResultSet(rs));
            }

            return result;

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi lấy danh sách dữ liệu", e);
        }
    }


    // 3. Đếm số bản ghi
    public long count() {
        String sql = "SELECT COUNT(*) FROM " + tableName();

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi đếm dữ liệu", e);
        }
    }


    // 4. Thêm mới
    public T save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity không được null");
        }

        String sql = insertSQL();

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            setInsertParameters(ps, entity);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    entity.setID(getGeneratedId(rs));
                } else {
                    throw new SQLException("Không lấy được ID tự sinh");
                }
            }

            return entity;

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi thêm dữ liệu", e);
        }
    }


    // 5. Cập nhật
    public T update(T entity) {
        if (entity == null || entity.getID() == null) {
            throw new IllegalArgumentException("Entity hoặc ID không hợp lệ");
        }

        String sql = updateSQL();

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            setUpdateParameters(ps, entity);
            ps.executeUpdate();

            return entity;

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi cập nhật dữ liệu", e);
        }
    }


    // 6. Xóa theo ID
    public boolean deleteById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID không được null");
        }

        String sql = "DELETE FROM " + tableName()
                + " WHERE " + idColumn() + " = ?";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setObject(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Lỗi khi xóa dữ liệu", e);
        }
    }


    // 7. Xóa entity
    public boolean delete(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity không được null");
        }

        return deleteById(entity.getID());
    }
}
