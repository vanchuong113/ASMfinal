<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<aside class="sidebar">

    <div class="widget">
        <h3 class="widget-title"><i class="fas fa-envelope-open-text"></i> Nhận bản tin</h3>
        <div class="widget-body">
            <form action="subscribe" method="POST" class="newsletter-form">
                <p style="font-size: 0.9rem; margin-bottom: 10px;">Để lại email để nhận tin mới nhất!</p>
                <input type="email" name="email" placeholder="Email của bạn..." required>
                <button type="submit" class="btn btn-secondary">
                    <i class="fas fa-paper-plane"></i> Đăng ký
                </button>
            </form>
        </div>
    </div>

    <div class="widget">
        <h3 class="widget-title"><i class="fas fa-fire"></i> Tin Hot nhất</h3>
        <div class="widget-body">
            <ul>
                <c:forEach var="news" items="${listHotNews}">
                    <li><a href="detail?id=${news.id}">${news.title}</a></li>
                </c:forEach>
            </ul>
        </div>
    </div>

    <div class="widget">
        <h3 class="widget-title"><i class="fas fa-clock"></i> Tin Mới nhất</h3>
        <div class="widget-body">
            <ul>
                <c:forEach var="news" items="${listNewestNews}">
                    <li><a href="detail?id=${news.id}">${news.title}</a></li>
                </c:forEach>
            </ul>
        </div>
    </div>
    
    <div class="widget">
        <h3 class="widget-title"><i class="fas fa-history"></i> Tin đã xem</h3>
        <div class="widget-body">
            <ul id="recently-viewed">
                <c:choose>
                    <c:when test="${not empty recentlyViewedList}">
                        <c:forEach var="news" items="${recentlyViewedList}">
                            <li><a href="detail?id=${news.id}">${news.title}</a></li>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <li>Bạn chưa xem tin nào gần đây.</li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </div>
    </div>

</aside>