package com.abcnews.dao;

import com.abcnews.entity.Newsletter;
import com.abcnews.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NewsletterDAO {

    private Connection conn = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    /**
     * Kiểm tra Email đã tồn tại chưa
     */
    public boolean checkEmailExists(String email) {
        String query = "SELECT COUNT(*) FROM NEWSLETTERS WHERE Email = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // Trả về true nếu count > 0
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }

    /**
     * Thêm Email mới vào CSDL
     */
    public boolean addEmail(String email) {
        String query = "INSERT INTO NEWSLETTERS (Email, Enabled) VALUES (?, 1)";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            
            return ps.executeUpdate() > 0; // Trả về true nếu insert thành công
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }

    // Các hàm CRUD khác cho Admin (sẽ làm sau)

    /**
     * Đóng các tài nguyên
     */
    private void closeResources() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
// 2 HÀM MỚI CHO CRUD
    
    /**
     * Lấy tất cả email đã đăng ký
     */
    public List<Newsletter> getAllSubscribers() {
        List<Newsletter> list = new ArrayList<>();
        String query = "SELECT * FROM NEWSLETTERS ORDER BY Email";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Newsletter(
                        rs.getString("Email"),
                        rs.getBoolean("Enabled")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
    
    /**
     * Xóa 1 email đăng ký
     */
    public boolean deleteSubscriber(String email) {
        String query = "DELETE FROM NEWSLETTERS WHERE Email = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, email);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
}