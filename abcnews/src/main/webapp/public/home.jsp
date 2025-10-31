<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trang chủ - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>

    <div class="page-wrapper">
        <jsp:include page="layout/header.jsp"/>

        <main class="main-content">
            <div class="container">
            
                <div class="content-area">
                    <h2 class="section-title">Tin tức nổi bật</h2>
                    
                    <div class="article-list">
                        <c:forEach var="news" items="${listHomeNews}">
                            <article class="article-card">
                                <div class="article-image">
                                    <a href="detail?id=${news.id}">
                                        <img src="${news.image}" 
                                             onerror="this.onerror=null; this.src='https://via.placeholder.com/300x200?text=ABC+News';">
                                    </a>
                                </div>
                                <div class="article-content">
                                    <h2 class="article-title">
                                        <a href="detail?id=${news.id}">${news.title}</a>
                                    </h2>
                                    <div class="article-meta">
                                        <span>
                                            <i class="fas fa-calendar-alt"></i> 
                                            <fmt:formatDate value="${news.postedDate}" pattern="dd/MM/yyyy"/>
                                        </span>
                                        <span><i class="fas fa-eye"></i> ${news.viewCount}</span>
                                    </div>
                                    <p class="article-excerpt">
                                        <c:choose>
                                            <c:when test="${news.content.length() > 200}">
                                                ${news.content.substring(0, 200)}...
                                            </c:when>
                                            <c:otherwise>
                                                ${news.content}
                                            </c:otherwise>
                                        </c:choose>
                                    </p>
                                    <a href="detail?id=${news.id}" class="read-more">Đọc thêm <i class="fas fa-arrow-right"></i></a>
                                </div>
                            </article>
                        </c:forEach>

                        <%-- ĐÂY LÀ THẺ ĐÓNG ĐÃ SỬA --%>
                        <c:if test="${empty listHomeNews}">
                            <p>Chưa có bản tin nổi bật nào.</p>
                        </c:if>

                    </div>
                </div>

                <jsp:include page="layout/sidebar.jsp"/>

            </div>
        </main>
        
        <jsp:include page="layout/footer.jsp"/>
    </div>

</body>
</html>