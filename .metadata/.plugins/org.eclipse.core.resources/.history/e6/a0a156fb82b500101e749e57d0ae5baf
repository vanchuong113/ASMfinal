<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trang quản trị - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body class="admin-body">

    <div class="admin-wrapper">
    
        <aside class="admin-sidebar">
            <div class="admin-logo">
                <a href="${pageContext.request.contextPath}/home">ABC<span>News</span></a>
            </div>
            
            <nav class="admin-nav">
                <ul>
                    <li><a href="${pageContext.request.contextPath}/home" target="_blank"><i class="fas fa-home"></i> Xem trang chủ</a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/manage-news" class="active"><i class="fas fa-newspaper"></i> Quản lý tin tức</a></li>
                    
                    <c:if test="${sessionScope.user.role == true}">
                        <li><a href="${pageContext.request.contextPath}/admin/manage-categories"><i class="fas fa-tags"></i> Quản lý loại tin</a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/manage-users"><i class="fas fa-users-cog"></i> Quản lý người dùng</a></li>
                        <li><a href="${pageContext.request.contextPath}/admin/manage-newsletter"><i class="fas fa-envelope"></i> Quản lý Newsletter</a></li>
                    </c:if>
                </ul>
            </nav>
        </aside>

        <main class="admin-main">
            <header class="admin-header">
                <div class="user-info">
                    <i class="fas fa-user-circle"></i> Chào, <strong>${sessionScope.user.fullname}</strong>
                    <a href="${pageContext.request.contextPath}/logout" style="margin-left: 15px;"><i class="fas fa-sign-out-alt"></i> Đăng xuất</a>
                </div>
            </header>
            
            <div class="admin-content">
                <h1>Chào mừng đến trang Quản trị</h1>
                <p>Đây là khu vực điều khiển của bạn.</p>
                <c:if test="${sessionScope.user.role == true}">
                    <p>Bạn là <strong>Quản trị viên</strong>. Bạn có toàn quyền quản lý hệ thống.</p>
                </c:if>
                <c:if test="${sessionScope.user.role == false}">
                    <p>Bạn là <strong>Phóng viên</strong>. Bạn có thể quản lý các bài viết của mình.</p>
                </c:if>
            </div>
        </main>
        
    </div>

</body>
</html>