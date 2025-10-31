package com.abcnews.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {

    private static final String SERVER_NAME = "localhost"; // Thay bằng tên Server của bạn
    private static final String DB_NAME = "abcnews";
    private static final String PORT = "1234"; // Port mặc định của SQL Server
    private static final String USER = "ngocvan"; // Thay bằng user của bạn
    private static final String PASSWORD = "123456"; // Thay bằng password của bạn

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        String connectionUrl = "jdbc:sqlserver://" + SERVER_NAME + ":" + PORT +
                ";databaseName=" + DB_NAME + ";user=" + USER + ";password=" + PASSWORD;
        
        // Sử dụng ;encrypt=true;trustServerCertificate=true; nếu bạn dùng
        // SQL Server 2016+ và không cấu hình SSL
        // connectionUrl += ";encrypt=true;trustServerCertificate=true;";

        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(connectionUrl);
    }

    public static void main(String[] args) {
        // Test kết nối
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("Kết nối CSDL thành công!");
            } else {
                System.out.println("Kết nối CSDL thất bại.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}