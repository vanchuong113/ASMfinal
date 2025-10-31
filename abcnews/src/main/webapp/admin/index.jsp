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
    
        <jsp:include page="layout/menu.jsp"/>

        <main class="admin-main">
            
            <jsp:include page="layout/header.jsp"/>
            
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