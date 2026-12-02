package dungnt.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionProvider {
    private final String url;
    private final String user;
    private final String password;

    public DbConnectionProvider() {
        this.url = "jdbc:mysql://localhost:3306/warehouse_db"
                + "?useUnicode=true"
                + "&characterEncoding=utf8"
                + "&useSSL=false"
                + "&allowPublicKeyRetrieval=true"
                + "&serverTimezone=Asia/Ho_Chi_Minh"
                + "&createDatabaseIfNotExist=true";
        ;
        this.user = "root";
        this.password = "123";
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Kết nối MySQL thất bại: " + e.getMessage());
            return false;
        }
    }
}
