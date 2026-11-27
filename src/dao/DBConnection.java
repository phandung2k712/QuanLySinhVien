package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=QuanLySinhVien;encrypt=true;trustServerCertificate=true;";

    

    private static final String USER = "sa";          // Đổi thành user SQL Server của bạn
    private static final String PASSWORD = "123456";    // Đổi thành mật khẩu SQL Server của bạn

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Không tìm thấy driver mssql-jdbc trong Libraries!", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Chạy riêng file này (Shift + F6) để test kết nối nhanh
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Kết nối SQL Server thành công!");
            }
        } catch (SQLException ex) {
            System.err.println("Kết nối thất bại: " + ex.getMessage());
        }
    }
}