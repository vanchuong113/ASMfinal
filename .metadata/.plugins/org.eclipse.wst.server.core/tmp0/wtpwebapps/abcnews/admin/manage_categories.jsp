<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Loại tin - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        .admin-content table { width: 100%; border-collapse: collapse; margin-top: 1.5rem; font-size: 0.9rem; }
        .admin-content th, .admin-content td { border: 1px solid var(--border-color); padding: 0.75rem; text-align: left; }
        .admin-content th { background-color: var(--light-color); }
        .action-buttons form { display: inline-block; margin: 0 2px; }
        .btn-sm { padding: 0.3rem 0.6rem; font-size: 0.8rem; border-radius: 3px; }
        .btn-edit { background-color: #007bff; color: white; }
        .btn-delete { background-color: #dc3545; color: white; }
        .admin-form { padding: 1.5rem; background: var(--light-color); border: 1px solid var(--border-color); border-radius: 5px; margin-bottom: 2rem; }
        .admin-form .form-group { margin-bottom: 1rem; }
        .admin-form label { font-weight: 500; }
        .admin-form input[type="text"] { width: 100%; padding: 0.5rem; border: 1px solid var(--border-color); border-radius: 5px; }
        .form-inline { display: flex; gap: 1rem; align-items: flex-end; }
        .form-inline .form-group { flex: 1; }
    </style>
</head>
<body class="admin-body">

    <div class="admin-wrapper">
        <jsp:include page="layout/menu.jsp">
            <jsp:param name="active" value="categories"/>
        </jsp:include>

        <main class="admin-main">
            <jsp:include page="layout/header.jsp"/>
            
            <div class="admin-content">
                <h1>${pageTitle}</h1>

                <form action="${pageContext.request.contextPath}/admin/manage-categories" method="POST" class="admin-form">
                    <h4>
                        <c:choose>
                            <c:when test="${not empty catToEdit}">Chỉnh sửa Loại tin</c:when>
                            <c:otherwise>Thêm Loại tin Mới</c:otherwise>
                        </c:choose>
                    </h4>
                    
                    <input type="hidden" name="id" value="${catToEdit.id}">
                    <div class="form-inline">
                        <div class="form-group">
                            <label for="name">Tên Loại tin</label>
                            <input type="text" id="name" name="name" value="${catToEdit.name}" required>
                        </div>
                        <div class="form-group">
                            <button type="submit" class="btn btn-primary">
                                <c:choose>
                                    <c:when test="${not empty catToEdit}"><i class="fas fa-save"></i> Cập nhật</c:when>
                                    <c:otherwise><i class="fas fa-plus"></i> Thêm mới</c:otherwise>
                                </c:choose>
                            </button>
                            <c:if test="${not empty catToEdit}">
                                <a href="${pageContext.request.contextPath}/admin/manage-categories" class="btn btn-cancel" style="margin-left: 5px;">Hủy</a>
                            </c:if>
                        </div>
                    </div>
                </form>

                <table>
                    <thead>
                        <tr>
                            <th>Mã Loại tin (ID)</th>
                            <th>Tên Loại tin</th>
                            <th>Hành động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="cat" items="${listCategories}">
                            <tr>
                                <td>${cat.id}</td>
                                <td>${cat.name}</td>
                                <td class="action-buttons">
                                    <a href="${pageContext.request.contextPath}/admin/manage-categories?action=edit&id=${cat.id}" 
                                       class="btn btn-sm btn-edit"><i class="fas fa-edit"></i> Sửa</a>
                                    
                                    <a href="${pageContext.request.contextPath}/admin/manage-categories?action=delete&id=${cat.id}"
                                       class="btn btn-sm btn-delete" 
                                       onclick="return confirm('Bạn có chắc muốn xóa loại tin này? Nếu có tin tức đang dùng, có thể gây lỗi!');">
                                       <i class="fas fa-trash"></i> Xóa
                                    </a>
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