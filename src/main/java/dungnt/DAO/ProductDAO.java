package dungnt.DAO;

import dungnt.config.DbConnectionProvider;
import dungnt.entity.Category;
import dungnt.entity.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO extends GenericDAO<Product, Integer> {
    CategoryDAO cDAO = new CategoryDAO(new DbConnectionProvider());
    public ProductDAO(DbConnectionProvider connectionProvider) {
        super(connectionProvider);
    }

    @Override
    protected String tableName() {
        return "products";
    }

    @Override
    protected String idColumn() {
        return "id";
    }

    @Override
    protected String insertSQL() {
        return "Insert into products (sku, name, category_id, unit, price, min_stock, active, cost_price, image_path, total_imported_cost, total_imported_qty, vat_rate)" + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String updateSQL() {
        return "Update products set" + "name = ?, category_id = ?, unit = ?, price = ?, min_stock = ?, active = ?, image_path = ?, total_imported_cost = ?, total_imported_qty = ?, vat_rate = ?";
    }

    @Override
    protected Product mapResultSet(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setID(rs.getInt("id"));
        p.setSku(rs.getString("sku"));
        p.setName(rs.getString("name"));
        p.setCategory(cDAO.findById(rs.getInt("category_id")));
        p.setUnit(rs.getString("unit"));
        p.setSalePrice(rs.getBigDecimal("price"));
        p.setMinStock(rs.getInt("min_stock"));
        p.setActive(rs.getBoolean("active"));
        p.setCostPrice(rs.getBigDecimal("cost_price"));
        p.setImagePath(rs.getString("image_path"));
        p.setTotalImportedCost(rs.getBigDecimal("total_imported_cost"));
        p.setTotalImportedQty(rs.getInt("total_imported_qty"));
        p.setVatRate(rs.getBigDecimal("vat_rate"));
        return p;
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Product entity) throws SQLException {

    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Product entity) throws SQLException {

    }

    @Override
    protected Integer getGeneratedId(ResultSet rs) throws SQLException {
        return 0;
    }
}
