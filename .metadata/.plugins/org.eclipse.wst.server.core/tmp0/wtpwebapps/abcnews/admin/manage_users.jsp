<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Người dùng - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin_table.css">
    <style>
        /* CSS riêng cho trang Admin Table */
        .admin-content table { width: 100%; border-collapse: collapse; margin-top: 1.5rem; font-size: 0.9rem; }
        .admin-content th, .admin-content td { border: 1px solid var(--border-color); padding: 0.75rem; text-align: left; }
        .admin-content th { background-color: var(--light-color); }
        .action-buttons form { display: inline-block; margin: 0 2px; }
        .btn-sm { padding: 0.3rem 0.6rem; font-size: 0.8rem; border-radius: 3px; }
        .btn-edit { background-color: #007bff; color: white; }
        .btn-delete { background-color: #dc3545; color: white; }
        .role-admin { color: var(--primary-color); font-weight: bold; }
        .role-reporter { color: var(--gray-color); font-weight: bold; }
    </style>
</head>
<body class="admin-body">

    <div class="admin-wrapper">
        <jsp:include page="layout/menu.jsp">
            <jsp:param name="active" value="users"/>
        </jsp:include>

        <main class="admin-main">
            <jsp:include page="layout/header.jsp"/>
            
            <div class="admin-content">
                <h1>${pageTitle}</h1>
                
                <a href="${pageContext.request.contextPath}/admin/user-form" class="btn btn-primary">
                    <i class="fas fa-user-plus"></i> Thêm người dùng mới
                </a>

                <table>
                    <thead>
                        <tr>
                            <th>Mã đăng nhập (ID)</th>
                            <th>Họ và Tên</th>
                            <th>Email</th>
                            <th>Vai trò</th>
                            <th>Hành động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="u" items="${listUsers}">
                            <tr>
                                <td>${u.id}</td>
                                <td>${u.fullname}</td>
                                <td>${u.email}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${u.role == true}">
                                            <span class="role-admin"><i class="fas fa-user-shield"></i> Quản trị</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="role-reporter"><i class="fas fa-user-edit"></i> Phóng viên</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="action-buttons">
                                    <a href="${pageContext.request.contextPath}/admin/user-form?id=${u.id}" 
                                       class="btn btn-sm btn-edit"><i class="fas fa-edit"></i> Sửa</a>
                                    
                                    <form action="${pageContext.request.contextPath}/admin/manage-users" method="POST"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa người dùng này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${u.id}">
                                        <button type="submit" class="btn btn-sm btn-delete" 
                                                ${sessionScope.user.id == u.id ? 'disabled' : ''}>
                                            <i class="fas fa-trash"></i> Xóa
                                        </button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </main>
    </div>
</body>
</html>