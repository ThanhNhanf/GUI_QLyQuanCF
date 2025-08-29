package ConnectDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtility {
    private static Connection con = null;
    private static final DBUtility instance = new DBUtility();

    private DBUtility() {
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DangNhap";
            String user = "sa";
            String password = "sapassword";
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException ex) {
            System.out.println("Error connecting to the database: " + ex.getMessage());
        }
    }

    public static DBUtility getInstance() {
        return instance;
    }

    public static Connection openConnection() {
        return con;
    }

    public void disconnect() {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void reconnect() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
            String url = "jdbc:sqlserver://localhost:1433;databaseName=DangNhap";
            String user = "sa";
            String password = "123456789";
            con = DriverManager.getConnection(url, user, password);
        } catch (SQLException ex) {
            System.out.println("Error reconnecting to the database: " + ex.getMessage());
        }
    }
}
