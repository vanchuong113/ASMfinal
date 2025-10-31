<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<aside class="admin-sidebar">
    <div class="admin-logo">
        <a href="${pageContext.request.contextPath}/home">ABC<span>News</span></a>
    </div>
    
    <nav class="admin-nav">
        <ul>
            <li>
                <a href="${pageContext.request.contextPath}/home" target="_blank">
                    <i class="fas fa-home"></i> Xem trang chủ
                </a>
            </li>
            <li>
                <a href="${pageContext.request.contextPath}/admin/manage-news" class="${param.active == 'news' ? 'active' : ''}">
                    <i class="fas fa-newspaper"></i> Quản lý tin tức
                </a>
            </li>
            
            <c:if test="${sessionScope.user.role == true}">
                <li>
                    <a href="${pageContext.request.contextPath}/admin/manage-categories" class="${param.active == 'categories' ? 'active' : ''}">
                        <i class="fas fa-tags"></i> Quản lý loại tin
                    </a>
                </li>
                <li>
                    <a href="${pageContext.request.contextPath}/admin/manage-users" class="${param.active == 'users' ? 'active' : ''}">
                        <i class="fas fa-users-cog"></i> Quản lý người dùng
                    </a>
                </li>
                <li>
                    <a href="${pageContext.request.contextPath}/admin/manage-newsletter" class="${param.active == 'newsletter' ? 'active' : ''}">
                        <i class="fas fa-envelope"></i> Quản lý Newsletter
                    </a>
                </li>
            </c:if>
        </ul>
    </nav>
</aside>