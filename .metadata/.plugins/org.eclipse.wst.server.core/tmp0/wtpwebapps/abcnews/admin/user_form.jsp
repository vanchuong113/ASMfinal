<%@ page contentType="text/HTML; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - ABC News</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        .admin-form .form-group { margin-bottom: 1.5rem; }
        .admin-form label { display: block; margin-bottom: 0.5rem; font-weight: 500; }
        .admin-form input[type="text"], .admin-form input[type="password"], .admin-form input[type="email"], .admin-form input[type="tel"], .admin-form input[type="date"], .admin-form select { width: 100%; padding: 0.75rem; border: 1px solid var(--border-color); border-radius: 5px; font-size: 1rem; }
        .form-actions { margin-top: 2rem; }
        .btn-cancel { background-color: var(--gray-color); color: white; margin-left: 1rem; }
        .form-row { display: flex; gap: 1.5rem; }
        .form-row .form-group { flex: 1; }
    </style>
</head>
<body class="admin-body">

    <div class="admin-wrapper">
        <jsp:include page="layout/menu.jsp">
            <jsp:param name="active" value="users"/>
        </jsp:include>

        <main class="admin-main">
            <jsp:include page="layout/header.jsp"/>
            
            <div class="admin-content">
                <h1>${pageTitle}</h1>
                
                <form action="${pageContext.request.contextPath}/admin/user-form" method="POST" class="admin-form">
                    
                    <c:if test="${not empty userToEdit}">
                        <input type="hidden" name="id" value="${userToEdit.id}">
                    </c:if>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="id">Mã đăng nhập (ID)</label>
                            <input type="text" id="id" name="newId" value="${userToEdit.id}" 
                                   ${not empty userToEdit ? 'readonly' : 'required'}>
                        </div>
                        <div class="form-group">
                            <label for="password">Mật khẩu</label>
                            <input type="password" id="password" name="password" value="${userToEdit.password}" required>
                        </div>
                    </div>
                    
                    <div class="form-group">
                        <label for="fullname">Họ và Tên</label>
                        <input type="text" id="fullname" name="fullname" value="${userToEdit.fullname}" required>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="birthday">Ngày sinh</label>
                            <fmt:formatDate var="dob" value="${userToEdit.birthday}" pattern="yyyy-MM-dd"/>
                            <input type="date" id="birthday" name="birthday" value="${dob}">
                        </div>
                        <div class="form-group">
                            <label for="gender">Giới tính</label>
                            <select id="gender" name="gender">
                                <option value="male" ${userToEdit.gender == true ? 'selected' : ''}>Nam</option>
                                <option value="female" ${userToEdit.gender == false ? 'selected' : ''}>Nữ</option>
                            </select>
                        </div>
                    </div>
                    
                    <div class="form-row">
                        <div class="form-group">
                            <label for="mobile">Điện thoại</label>
                            <input type="tel" id="mobile" name="mobile" value="${userToEdit.mobile}">
                        </div>
                        <div class="form-group">
                            <label for="email">Email</label>
                            <input type="email" id="email" name="email" value="${userToEdit.email}">
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="role">Vai trò</label>
                        <select id="role" name="role">
                            <option value="admin" ${userToEdit.role == true ? 'selected' : ''}>Quản trị (Admin)</option>
                            <option value="reporter" ${userToEdit.role == false ? 'selected' : ''}>Phóng viên (Reporter)</option>
                        </select>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Lưu Người dùng</button>
                        <a href="${pageContext.request.contextPath}/admin/manage-users" class="btn btn-cancel">
                            <i class="fas fa-times"></i> Hủy
                        </a>
                    </div>
                </form>

            </div>
        </main>
    </div>
</body>
</html>