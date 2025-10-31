package com.abcnews.dao;

import com.abcnews.entity.News;
import com.abcnews.utils.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NewsDAO {

    private Connection conn = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    
    // Hàm chung để parse ResultSet thành News
    private News mapResultSetToNews(ResultSet rs) throws SQLException {
        News news = new News();
        news.setId(rs.getString("Id"));
        news.setTitle(rs.getString("Title"));
        news.setContent(rs.getString("Content"));
        news.setImage(rs.getString("Image"));
        news.setPostedDate(rs.getDate("PostedDate"));
        news.setAuthor(rs.getString("Author"));
        news.setViewCount(rs.getInt("ViewCount"));
        news.setCategoryId(rs.getString("CategoryId"));
        news.setHome(rs.getBoolean("Home"));
        news.setApproved(rs.getBoolean("Approved"));
        return news;
    }

    /**
     * Lấy 5 tin hot nhất (nhiều lượt xem nhất)
     * Chỉ lấy tin đã duyệt
     */
    public List<News> getTop5HotNews() {
        List<News> list = new ArrayList<>();
        String query = "SELECT TOP 5 * FROM NEWS WHERE Approved = 1 ORDER BY ViewCount DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToNews(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }

    /**
     * Lấy 5 tin mới nhất
     * Chỉ lấy tin đã duyệt
     */
    public List<News> getTop5NewestNews() {
        List<News> list = new ArrayList<>();
        String query = "SELECT TOP 5 * FROM NEWS WHERE Approved = 1 ORDER BY PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToNews(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }

    /**
     * Lấy các tin được ghim lên trang chủ
     * Chỉ lấy tin đã duyệt
     */
    public List<News> getHomeNews() {
        List<News> list = new ArrayList<>();
        // Lấy các tin có Home = 1, đã duyệt, và mới nhất
        String query = "SELECT * FROM NEWS WHERE Home = 1 AND Approved = 1 ORDER BY PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToNews(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }

    // Các phương thức CRUD khác (sẽ làm ở Giai đoạn 3 & 4)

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
// 5 HÀM MỚI BẮT ĐẦU TỪ ĐÂY
    
    /**
     * Tăng lượt xem của bản tin
     */
    public void increaseViewCount(String newsId) {
        String query = "UPDATE NEWS SET ViewCount = ViewCount + 1 WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, newsId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Lưu ý: Không đóng connection ở đây nếu hàm này được gọi
            // từ một hàm khác đang dùng connection.
            // Tạm thời để an toàn, chúng ta đóng.
            closeResources();
        }
    }

    /**
     * Lấy 1 bản tin theo ID
     * (Join với Bảng User và Category để lấy tên Tác giả, tên Loại tin)
     */
    public News getNewsById(String newsId) {
        String query = "SELECT t1.*, t2.Name AS CategoryName, t3.Fullname AS AuthorName " +
                       "FROM NEWS t1 " +
                       "JOIN CATEGORIES t2 ON t1.CategoryId = t2.Id " +
                       "JOIN USERS t3 ON t1.Author = t3.Id " +
                       "WHERE t1.Id = ? AND t1.Approved = 1";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, newsId);
            rs = ps.executeQuery();
            if (rs.next()) {
                News news = mapResultSetToNews(rs); // Dùng lại hàm cũ
                news.setCategoryName(rs.getString("CategoryName"));
                news.setAuthorName(rs.getString("AuthorName"));
                return news;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return null; // Không tìm thấy tin
    }

    /**
     * Lấy tất cả bản tin theo Loại tin (CategoryId)
     */
    public List<News> getNewsByCategoryId(String categoryId) {
        List<News> list = new ArrayList<>();
        String query = "SELECT * FROM NEWS WHERE CategoryId = ? AND Approved = 1 ORDER BY PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, categoryId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToNews(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
    
    /**
     * Lấy 5 tin liên quan (cùng loại tin, trừ tin hiện tại)
     */
    public List<News> getTop5RelatedNews(String categoryId, String currentNewsId) {
        List<News> list = new ArrayList<>();
        String query = "SELECT TOP 5 * FROM NEWS " +
                       "WHERE CategoryId = ? AND Id != ? AND Approved = 1 " +
                       "ORDER BY PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, categoryId);
            ps.setString(2, currentNewsId);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToNews(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
    
    /**
     * Lấy tin tức (bản rút gọn) theo List ID
     * Dùng cho chức năng "Tin đã xem"
     */
    public List<News> getNewsByIdList(List<String> listId) {
        List<News> list = new ArrayList<>();
        if (listId.isEmpty()) {
            return list;
        }

        // Tạo chuỗi IN (?,?,?)
        StringBuilder inClause = new StringBuilder();
        for (int i = 0; i < listId.size(); i++) {
            inClause.append("?");
            if (i < listId.size() - 1) {
                inClause.append(",");
            }
        }
        
        // Sắp xếp theo thứ tự trong list ID
        String query = "SELECT Id, Title FROM NEWS WHERE Id IN (" + inClause.toString() + ") " +
                       "ORDER BY CHARINDEX(Id, ?)";
        
        String idOrder = String.join(",", listId);

        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            
            int index = 1;
            for (String id : listId) {
                ps.setString(index++, id);
            }
            ps.setString(index, idOrder);

            rs = ps.executeQuery();
            while (rs.next()) {
                News news = new News();
                news.setId(rs.getString("Id"));
                news.setTitle(rs.getString("Title"));
                list.add(news);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
// HÀM MỚI BỔ SUNG
    
    /**
     * Tìm kiếm tin tức theo tiêu đề
     */
    public List<News> searchNewsByTitle(String keyword) {
        List<News> list = new ArrayList<>();
        // Tìm kiếm không phân biệt hoa thường và hỗ trợ Unicode
        String query = "SELECT * FROM NEWS WHERE Title LIKE ? AND Approved = 1 ORDER BY PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, "%" + keyword + "%"); // N'%' + keyword + '%'
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToNews(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
// 7 HÀM MỚI CHO CRUD
    
    /**
     * Lấy tất cả tin tức (cho Admin)
     * Bao gồm cả tin chưa duyệt, và join tên tác giả, loại tin
     */
    public List<News> getAllNewsForAdmin() {
        List<News> list = new ArrayList<>();
        String query = "SELECT t1.*, t2.Name AS CategoryName, t3.Fullname AS AuthorName " +
                       "FROM NEWS t1 " +
                       "LEFT JOIN CATEGORIES t2 ON t1.CategoryId = t2.Id " +
                       "LEFT JOIN USERS t3 ON t1.Author = t3.Id " +
                       "ORDER BY t1.PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                News news = mapResultSetToNews(rs);
                news.setCategoryName(rs.getString("CategoryName"));
                news.setAuthorName(rs.getString("AuthorName"));
                list.add(news);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }

    /**
     * Lấy tất cả tin tức của 1 Phóng viên (cho Reporter)
     */
    public List<News> getNewsByAuthor(String authorId) {
        List<News> list = new ArrayList<>();
        String query = "SELECT t1.*, t2.Name AS CategoryName " +
                       "FROM NEWS t1 " +
                       "LEFT JOIN CATEGORIES t2 ON t1.CategoryId = t2.Id " +
                       "WHERE t1.Author = ? " +
                       "ORDER BY t1.PostedDate DESC";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, authorId);
            rs = ps.executeQuery();
            while (rs.next()) {
                News news = mapResultSetToNews(rs);
                news.setCategoryName(rs.getString("CategoryName"));
                list.add(news);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
    
    /**
     * Lấy 1 bản tin theo ID (dùng cho việc Edit, lấy cả tin chưa duyệt)
     */
    public News getNewsByIdForEditing(String newsId) {
        String query = "SELECT * FROM NEWS WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, newsId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToNews(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return null;
    }

    /**
     * Thêm bản tin mới (Phóng viên đăng)
     * Mặc định Approved = 0 (chờ duyệt)
     */
    public boolean insertNews(News news) {
        String query = "INSERT INTO NEWS (Id, Title, Content, Image, PostedDate, Author, CategoryId, Home, Approved) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 0)"; // Mặc định Approved = 0
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, news.getId());
            ps.setString(2, news.getTitle());
            ps.setString(3, news.getContent());
            ps.setString(4, news.getImage());
            ps.setDate(5, new java.sql.Date(news.getPostedDate().getTime()));
            ps.setString(6, news.getAuthor());
            ps.setString(7, news.getCategoryId());
            ps.setBoolean(8, news.isHome());
            
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
    
    /**
     * Cập nhật bản tin
     * Nếu Phóng viên sửa, tin sẽ tự động chuyển về 'Chờ duyệt' (Approved = 0)
     */
    public boolean updateNews(News news, boolean isReporterEditing) {
        // Nếu là phóng viên sửa, set Approved = 0. Nếu Admin sửa, giữ nguyên trạng thái duyệt.
        String approvalQuery = isReporterEditing ? ", Approved = 0" : "";

        String query = "UPDATE NEWS SET Title = ?, Content = ?, Image = ?, CategoryId = ?, Home = ?" +
                       approvalQuery + " WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, news.getTitle());
            ps.setString(2, news.getContent());
            ps.setString(3, news.getImage());
            ps.setString(4, news.getCategoryId());
            ps.setBoolean(5, news.isHome());
            ps.setString(6, news.getId());
            
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
    
    /**
     * Xóa bản tin
     */
    public boolean deleteNews(String newsId) {
        String query = "DELETE FROM NEWS WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, newsId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }

    /**
     * Duyệt tin (cho Admin)
     */
    public boolean updateApprovalStatus(String newsId, boolean approved) {
        String query = "UPDATE NEWS SET Approved = ? WHERE Id = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setBoolean(1, approved);
            ps.setString(2, newsId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return false;
    }
// 4 HÀM MỚI CHO PHÂN TRANG
    
    /**
     * Đếm tổng số tin (cho Admin)
     */
    public int getTotalNewsCountForAdmin() {
        String query = "SELECT COUNT(*) FROM NEWS";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Trả về tổng số
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return 0;
    }
    
    /**
     * Đếm tổng số tin (cho Reporter)
     */
    public int getTotalNewsCountForReporter(String authorId) {
        String query = "SELECT COUNT(*) FROM NEWS WHERE Author = ?";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, authorId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // Trả về tổng số
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return 0;
    }

    /**
     * Lấy tin tức có phân trang (cho Admin)
     */
    public List<News> getNewsPagingForAdmin(int pageIndex, int pageSize) {
        List<News> list = new ArrayList<>();
        String query = "SELECT t1.*, t2.Name AS CategoryName, t3.Fullname AS AuthorName " +
                       "FROM NEWS t1 " +
                       "LEFT JOIN CATEGORIES t2 ON t1.CategoryId = t2.Id " +
                       "LEFT JOIN USERS t3 ON t1.Author = t3.Id " +
                       "ORDER BY t1.PostedDate DESC " +
                       "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setInt(1, (pageIndex - 1) * pageSize); // Offset
            ps.setInt(2, pageSize);                   // Fetch
            rs = ps.executeQuery();
            while (rs.next()) {
                News news = mapResultSetToNews(rs);
                news.setCategoryName(rs.getString("CategoryName"));
                news.setAuthorName(rs.getString("AuthorName"));
                list.add(news);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
    
    /**
     * Lấy tin tức có phân trang (cho Reporter)
     */
    public List<News> getNewsPagingForReporter(String authorId, int pageIndex, int pageSize) {
        List<News> list = new ArrayList<>();
        String query = "SELECT t1.*, t2.Name AS CategoryName " +
                       "FROM NEWS t1 " +
                       "LEFT JOIN CATEGORIES t2 ON t1.CategoryId = t2.Id " +
                       "WHERE t1.Author = ? " +
                       "ORDER BY t1.PostedDate DESC " +
                       "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";
        try {
            conn = DBContext.getConnection();
            ps = conn.prepareStatement(query);
            ps.setString(1, authorId);
            ps.setInt(2, (pageIndex - 1) * pageSize); // Offset
            ps.setInt(3, pageSize);                   // Fetch
            rs = ps.executeQuery();
            while (rs.next()) {
                News news = mapResultSetToNews(rs);
                news.setCategoryName(rs.getString("CategoryName"));
                list.add(news);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
        return list;
    }
}