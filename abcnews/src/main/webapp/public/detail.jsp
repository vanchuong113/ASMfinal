<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${newsDetail.title} - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>

    <div class="page-wrapper">
        <jsp:include page="layout/header.jsp"/>

        <main class="main-content">
            <div class="container">
            
                <div class="content-area">
                    
                    <c:choose>
                        <c:when test="${not empty newsDetail}">
                            <article class="article-detail">
                                <h1 class="article-detail-title">${newsDetail.title}</h1>
                                
                                <div class="article-meta">
                                    <span>
                                        <i class="fas fa-user-edit"></i> 
                                        <strong>${newsDetail.authorName}</strong>
                                    </span>
                                    <span>
                                        <i class="fas fa-calendar-alt"></i> 
                                        <fmt:formatDate value="${newsDetail.postedDate}" pattern="dd/MM/yyyy HH:mm"/>
                                    </span>
                                    <span><i class="fas fa-eye"></i> ${newsDetail.viewCount}</span>
                                    <span>
                                        <i class="fas fa-tag"></i>
                                        <a href="category?cid=${newsDetail.categoryId}" style="font-weight: bold;">
                                            ${newsDetail.categoryName}
                                        </a>
                                    </span>
                                </div>
                                
                                <div class="article-detail-image">
                                    <img src="${newsDetail.image}" 
                                         onerror="this.onerror=null; this.src='https://via.placeholder.com/800x450?text=ABC+News';">
                                </div>

                                <div class="article-detail-content">
                                    ${newsDetail.content}
                                </div>
                            </article>
                            
                            <h2 class="section-title" style="margin-top: 2rem;">Tin cùng chuyên mục</h2>
                            <div class="widget-body">
                                <ul>
                                    <c:forEach var="news" items="${relatedNews}">
                                        <li><a href="detail?id=${news.id}">${news.title}</a></li>
                                    </c:forEach>
                                    <c:if test="${empty relatedNews}">
                                        <li>Không có tin nào liên quan.</li>
                                    </c:if>
                                </ul>
                            </div>
                            
                        </c:when>
                        <c:otherwise>
                            <h1 class="article-detail-title">Không tìm thấy bản tin</h1>
                            <p>Bản tin bạn yêu cầu không tồn tại hoặc đã bị xóa.</p>
                        </c:otherwise>
                    </c:choose>

                </div>

                <jsp:include page="layout/sidebar.jsp"/>

            </div>
        </main>
        
        <jsp:include page="layout/footer.jsp"/>
    </div>

</body>
</html>