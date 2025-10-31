<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Tin tức - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        /* CSS riêng cho trang Admin Table */
        .admin-content table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 1.5rem;
            font-size: 0.9rem;
        }
        .admin-content th, .admin-content td {
            border: 1px solid var(--border-color);
            padding: 0.75rem;
            text-align: left;
        }
        .admin-content th {
            background-color: var(--light-color);
        }
        .admin-content td img {
            width: 100px;
            height: 60px;
            object-fit: cover;
            border-radius: 5px;
        }
        .action-buttons form {
            display: inline-block;
            margin: 0 2px;
        }
        .btn-sm {
            padding: 0.3rem 0.6rem;
            font-size: 0.8rem;
            border-radius: 3px;
        }
        .btn-edit { background-color: #007bff; color: white; }
        .btn-delete { background-color: #dc3545; color: white; }
        .btn-approve { background-color: #28a745; color: white; }
        .btn-unapprove { background-color: #ffc107; color: black; }
        
        .status-approved { color: #28a745; font-weight: bold; }
        .status-pending { color: #fd7e14; font-weight: bold; }
        
        .admin-message {
            padding: 1rem;
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
            border-radius: 5px;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body class="admin-body">

    <div class="admin-wrapper">
        <jsp:include page="layout/menu.jsp"/>

        <main class="admin-main">
            <jsp:include page="layout/header.jsp"/>
            
            <div class="admin-content">
                <h1>${pageTitle}</h1>

                <a href="${pageContext.request.contextPath}/admin/news-form" class="btn btn-primary">
                    <i class="fas fa-plus"></i> Thêm bản tin mới
                </a>
                
                <c:if test="${not empty sessionScope.adminMessage}">
                    <div class="admin-message">
                        ${sessionScope.adminMessage}
                    </div>
                    <c:remove var="adminMessage" scope="session"/>
                </c:if>

                <table>
                    <thead>
                        <tr>
                            <th>Ảnh</th>
                            <th>Tiêu đề</th>
                            <c:if test="${sessionScope.user.role == true}">
                                <th>Tác giả</th>
                            </c:if>
                            <th>Loại tin</th>
                            <th>Ngày đăng</th>
                            <th>Trạng thái</th>
                            <th>Hành động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="news" items="${listNews}">
                            <tr>
                                <td><img src="${news.image}" onerror="this.src='https://via.placeholder.com/100x60?text=No+Image';"></td>
                                <td>${news.title}</td>
                                
                                <c:if test="${sessionScope.user.role == true}">
                                    <td>${news.authorName}</td>
                                </c:if>
                                
                                <td>${news.categoryName}</td>
                                <td><fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${news.approved == true}">
                                            <span class="status-approved"><i class="fas fa-check-circle"></i> Đã duyệt</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="status-pending"><i class="fas fa-clock"></i> Chờ duyệt</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="action-buttons">
                                    <a href="${pageContext.request.contextPath}/admin/news-form?id=${news.id}" 
                                       class="btn btn-sm btn-edit"><i class="fas fa-edit"></i> Sửa</a>
                                    
                                    <form action="${pageContext.request.contextPath}/admin/manage-news" method="POST"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa bản tin này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${news.id}">
                                        <button type="submit" class="btn btn-sm btn-delete"><i class="fas fa-trash"></i> Xóa</button>
                                    </form>
                                    
                                    <c:if test="${sessionScope.user.role == true}">
                                        <c:if test="${news.approved == false}">
                                            <form action="${pageContext.request.contextPath}/admin/manage-news" method="POST">
                                                <input type="hidden" name="action" value="approve">
                                                <input type="hidden" name="id" value="${news.id}">
                                                <button type="submit" class="btn btn-sm btn-approve"><i class="fas fa-check"></i> Duyệt</button>
                                            </form>
                                        </c:if>
                                        <c:if test="${news.approved == true}">
                                            <form action="${pageContext.request.contextPath}/admin/manage-news" method="POST">
                                                <input type="hidden" name="action" value="unapprove">
                                                <input type="hidden" name="id" value="${news.id}">
                                                <button type="submit" class="btn btn-sm btn-unapprove"><i class="fas fa-times"></i> Bỏ duyệt</button>
                                            </form>
                                        </c:if>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <div class="pagination">
                    <c:if test="${currentPage > 1}">
                        <a href="manage-news?page=${currentPage - 1}">&laquo;</a>
                    </c:if>

                    <c:forEach begin="1" end="${totalPage}" var="i">
                        <a href="manage-news?page=${i}" 
                           class="${i == currentPage ? 'active' : ''}">${i}</a>
                    </c:forEach>
                    
                    <c:if test="${currentPage < totalPage}">
                        <a href="manage-news?page=${currentPage + 1}">&raquo;</a>
                    </c:if>
                </div>
                </div>
        </main>
    </div>
</body>
</html>