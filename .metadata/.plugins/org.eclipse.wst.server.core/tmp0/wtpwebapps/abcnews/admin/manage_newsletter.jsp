<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Newsletter - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        .admin-content table { width: 100%; border-collapse: collapse; margin-top: 1.5rem; font-size: 0.9rem; }
        .admin-content th, .admin-content td { border: 1px solid var(--border-color); padding: 0.75rem; text-align: left; }
        .admin-content th { background-color: var(--light-color); }
        .action-buttons form { display: inline-block; margin: 0 2px; }
        .btn-sm { padding: 0.3rem 0.6rem; font-size: 0.8rem; border-radius: 3px; }
        .btn-delete { background-color: #dc3545; color: white; }
    </style>
</head>
<body class="admin-body">

    <div class="admin-wrapper">
        <jsp:include page="layout/menu.jsp">
            <jsp:param name="active" value="newsletter"/>
        </jsp:include>

        <main class="admin-main">
            <jsp:include page="layout/header.jsp"/>
            
            <div class="admin-content">
                <h1>${pageTitle}</h1>
                
                <table>
                    <thead>
                        <tr>
                            <th>Email</th>
                            <th>Trạng thái</th>
                            <th>Hành động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="sub" items="${listSubscribers}">
                            <tr>
                                <td>${sub.email}</td>
                                <td>
                                    <c:if test="${sub.enabled == true}">Đang hoạt động</c:if>
                                </td>
                                <td class="action-buttons">
                                    <form action="${pageContext.request.contextPath}/admin/manage-newsletter" method="POST"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa email này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="email" value="${sub.email}">
                                        <button type="submit" class="btn btn-sm btn-delete">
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