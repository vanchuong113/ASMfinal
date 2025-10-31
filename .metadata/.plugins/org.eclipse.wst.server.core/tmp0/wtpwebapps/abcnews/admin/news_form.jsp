<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        /* CSS riêng cho form */
        .admin-form .form-group {
            margin-bottom: 1.5rem;
        }
        .admin-form label {
            display: block;
            margin-bottom: 0.5rem;
            font-weight: 500;
        }
        .admin-form input[type="text"],
        .admin-form input[type="url"],
        .admin-form textarea,
        .admin-form select {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid var(--border-color);
            border-radius: 5px;
            font-size: 1rem;
        }
        .admin-form textarea {
            min-height: 200px;
            font-family: var(--body-font);
        }
        .admin-form .checkbox-group {
            display: flex;
            align-items: center;
        }
        .admin-form .checkbox-group input {
            margin-right: 0.5rem;
        }
        .form-actions {
            margin-top: 2rem;
        }
        .btn-cancel {
            background-color: var(--gray-color);
            color: white;
            margin-left: 1rem;
        }
    </style>
</head>
<body class="admin-body">

    <div class="admin-wrapper">
        <jsp:include page="layout/menu.jsp"/>

        <main class="admin-main">
            <jsp:include page="layout/header.jsp"/>
            
            <div class="admin-content">
                <h1>${pageTitle}</h1>
                
                <c:if test="${not empty news && sessionScope.user.role == false && news.approved == true}">
                    <div class="notification-bar info" style="margin-bottom: 1rem;">
                        <i class="fas fa-exclamation-triangle"></i> 
                        <strong>Lưu ý:</strong> Tin này đã được duyệt. Sửa lại sẽ đưa tin về trạng thái "Chờ duyệt".
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/admin/news-form" method="POST" class="admin-form">
                    
                    <c:if test="${not empty news}">
                        <input type="hidden" name="id" value="${news.id}">
                    </c:if>

                    <div class="form-group">
                        <label for="title">Tiêu đề bản tin</label>
                        <input type="text" id="title" name="title" value="${news.title}" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="content">Nội dung</label>
                        <textarea id="content" name="content" required>${news.content}</textarea>
                    </div>
                    
                    <div class="form-group">
                        <label for="image">Link Hình ảnh (URL)</label>
                        <input type="url" id="image" name="image" value="${news.image}" placeholder="https://example.com/image.jpg">
                    </div>
                    
                    <div class="form-group">
                        <label for="categoryId">Loại tin</label>
                        <select id="categoryId" name="categoryId" required>
                            <option value="">-- Chọn loại tin --</option>
                            <c:forEach var="cat" items="${listCategories}">
                                <option value="${cat.id}" ${news.categoryId == cat.id ? 'selected' : ''}>
                                    ${cat.name}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    
                    <div class="form-group checkbox-group">
                        <input type="checkbox" id="home" name="home" value="true" ${news.home ? 'checked' : ''}>
                        <label for="home">Hiển thị trên Trang chủ (Trang nhất)?</label>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Lưu bản tin</button>
                        <a href="${pageContext.request.contextPath}/admin/manage-news" class="btn btn-cancel">
                            <i class="fas fa-times"></i> Hủy
                        </a>
                    </div>
                </form>

            </div>
        </main>
    </div>
</body>
</html>