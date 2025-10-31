<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<header class="admin-header">
    <div class="user-info" style="margin-left: auto;"> <i class="fas fa-user-circle"></i> Chào, <strong>${sessionScope.user.fullname}</strong>
        <a href="${pageContext.request.contextPath}/logout" style="margin-left: 15px;">
            <i class="fas fa-sign-out-alt"></i> Đăng xuất
        </a>
    </div>
</header>