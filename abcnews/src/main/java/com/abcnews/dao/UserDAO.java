package com.abcnews.dao;

import com.abcnews.entity.User;
import com.abcnews.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private Connection conn = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    /**
     * Kiểm tra đăng nhập
     */
    public User checkLogin(String userId, String password) {
        String query = "SELECT * FROM USERS WHERE Id = ? AND Password = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, userId);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getString("Id"),
                        rs.getString("Password"),
                        rs.getString("Fullname"),
                        rs.getDate("Birthday"),
                        rs.getBoolean("Gender"),
                        rs.getString("Mobile"),
                        rs.getString("Email"),
                        rs.getBoolean("Role")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return null;
    }

    // Các phương thức CRUD khác cho User (sẽ làm ở Giai đoạn 4)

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
// 5 HÀM MỚI CHO CRUD
    
    /**
     * Lấy tất cả người dùng (Admin, Reporter)
     */
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String query = "SELECT * FROM USERS";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new User(
                        rs.getString("Id"),
                        rs.getString("Password"),
                        rs.getString("Fullname"),
                        rs.getDate("Birthday"),
                        rs.getBoolean("Gender"),
                        rs.getString("Mobile"),
                        rs.getString("Email"),
                        rs.getBoolean("Role")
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
     * Lấy 1 người dùng theo ID
     */
    public User getUserById(String userId) {
        String query = "SELECT * FROM USERS WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, userId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getString("Id"),
                        rs.getString("Password"),
                        rs.getString("Fullname"),
                        rs.getDate("Birthday"),
                        rs.getBoolean("Gender"),
                        rs.getString("Mobile"),
                        rs.getString("Email"),
                        rs.getBoolean("Role")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return null;
    }
    
    /**
     * Thêm người dùng mới
     */
    public boolean insertUser(User user) {
        String query = "INSERT INTO USERS (Id, Password, Fullname, Birthday, Gender, Mobile, Email, Role) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, user.getId());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFullname());
            ps.setDate(4, new java.sql.Date(user.getBirthday().getTime()));
            ps.setBoolean(5, user.isGender());
            ps.setString(6, user.getMobile());
            ps.setString(7, user.getEmail());
            ps.setBoolean(8, user.isRole());
            
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
    
    /**
     * Cập nhật người dùng
     */
    public boolean updateUser(User user) {
        String query = "UPDATE USERS SET Password = ?, Fullname = ?, Birthday = ?, Gender = ?, Mobile = ?, Email = ?, Role = ? " +
                       "WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, user.getPassword());
            ps.setString(2, user.getFullname());
            ps.setDate(3, new java.sql.Date(user.getBirthday().getTime()));
            ps.setBoolean(4, user.isGender());
            ps.setString(5, user.getMobile());
            ps.setString(6, user.getEmail());
            ps.setBoolean(7, user.isRole());
            ps.setString(8, user.getId());
            
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
    
    /**
     * Xóa người dùng
     */
    public boolean deleteUser(String userId) {
        String query = "DELETE FROM USERS WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, userId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            // Lỗi khóa ngoại nếu User này có bài đăng
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
}