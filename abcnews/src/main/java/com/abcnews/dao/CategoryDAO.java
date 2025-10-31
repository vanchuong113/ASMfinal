package com.abcnews.dao;

import com.abcnews.entity.Category;
import com.abcnews.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {

    private Connection conn = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    /**
     * Lấy tất cả loại tin
     */
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String query = "SELECT * FROM CATEGORIES";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Category(
                        rs.getString("Id"),
                        rs.getString("Name")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }

    // Các phương thức CRUD khác cho Category (sẽ làm ở Giai đoạn 4)
    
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
// HÀM MỚI
    
    /**
     * Lấy 1 Loại tin theo ID
     */
    public Category getCategoryById(String categoryId) {
        String query = "SELECT * FROM CATEGORIES WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, categoryId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return new Category(
                        rs.getString("Id"),
                        rs.getString("Name")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return null;
    }
// 3 HÀM MỚI CHO CRUD
    
    /**
     * Thêm loại tin mới
     */
    public boolean insertCategory(Category cat) {
        String query = "INSERT INTO CATEGORIES (Id, Name) VALUES (?, ?)";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, cat.getId());
            ps.setString(2, cat.getName());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
    
    /**
     * Cập nhật loại tin
     */
    public boolean updateCategory(Category cat) {
        String query = "UPDATE CATEGORIES SET Name = ? WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, cat.getName());
            ps.setString(2, cat.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
    
    /**
     * Xóa loại tin
     */
    public boolean deleteCategory(String catId) {
        String query = "DELETE FROM CATEGORIES WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, catId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            // Có thể lỗi do khóa ngoại (nếu có tin tức thuộc loại này)
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
}