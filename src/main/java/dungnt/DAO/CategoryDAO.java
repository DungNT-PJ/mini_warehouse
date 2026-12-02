package dungnt.DAO;

import dungnt.config.DbConnectionProvider;
import dungnt.entity.Category;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoryDAO extends GenericDAO<Category, Integer>{

    public CategoryDAO(DbConnectionProvider connectionProvider){
        super(connectionProvider);
    }

    @Override
    protected String tableName() {
        return "categories";
    }

    @Override
    protected String idColumn() {
        return "id";
    }

    @Override
    protected String insertSQL() {
        return "Insert into categories (name, description) values (?, ?)";
    }

    @Override
    protected String updateSQL() {
        return "Update categories set name = ?, description = ? where id = ?";
    }

    @Override
    protected Category mapResultSet(ResultSet rs) throws SQLException {
        Category c = new Category();
        c.setID(rs.getInt("id"));
        c.setName(rs.getString("name"));
        c.setDescription(rs.getString("description"));
        return c;
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Category c) throws SQLException {
        ps.setString(1, c.getName());
        ps.setString(2, c.getDescription());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Category c) throws SQLException {
        ps.setString(1, c.getName());
        ps.setString(2, c.getDescription());
        ps.setInt(3, c.getID());
    }

    @Override
    protected Integer getGeneratedId(ResultSet rs) throws SQLException {
        return rs.getInt("id");
    }
}
