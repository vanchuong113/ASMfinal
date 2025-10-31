<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header class="main-header">
    <div class="container">
        <a href="home" class="logo">ABC<span>News</span></a>
        <div class="user-session">
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <span>
                        <i class="fas fa-user-circle"></i> Xin chào, <strong>${sessionScope.user.fullname}</strong>
                    </span>
                    
                    <c:if test="${sessionScope.user.role == true}">
                        <a href="admin"><i class="fas fa-tachometer-alt"></i> Quản trị</a>
                    </c:if>
                    <c:if test="${sessionScope.user.role == false}">
                        <a href="admin"><i class="fas fa-edit"></i> Quản lý tin</a>
                    </c:if>

                    <a href="logout"><i class="fas fa-sign-out-alt"></i> Đăng xuất</a>
                </c:when>
                <c:otherwise>
                    <a href="login"><i class="fas fa-sign-in-alt"></i> Đăng nhập</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</header>
<nav class="main-nav">
    <div class="container">
        <ul>
            <li><a href="home"><i class="fas fa-home"></i> Trang chủ</a></li>
            <c:forEach var="cat" items="${listCategories}">
                <li><a href="category?cid=${cat.id}">${cat.name}</a></li>
            </c:forEach>
        </ul>
    </div>
</nav>