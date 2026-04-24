<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bai 3 - Add Food</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { max-width: 480px; }
        label { display: block; margin-top: 14px; font-weight: bold; }
        input, select { width: 100%; padding: 8px; box-sizing: border-box; }
        button { margin-top: 16px; padding: 10px 16px; }
        .error { color: #b00020; margin-top: 12px; }
    </style>
</head>
<body>
<h2>Bai 3 - Them mon an moi</h2>
<p>Phien ban co ban: file duoc luu theo ten goc, sau khi them se hien thi ket qua ngay tai server, khong redirect.</p>
<c:if test="${not empty error}">
    <p class="error">${error}</p>
</c:if>
<form action="${pageContext.request.contextPath}/foods" method="post" enctype="multipart/form-data">
    <label for="name">Ten mon</label>
    <input type="text" id="name" name="name" value="${food.name}">

    <label for="category">Danh muc</label>
    <select id="category" name="category">
        <c:forEach items="${categories}" var="category">
            <option value="${category}"
                <c:if test="${food.category == category}">selected="selected"</c:if>>${category}</option>
        </c:forEach>
    </select>

    <label for="price">Gia tien</label>
    <input type="number" step="0.01" id="price" name="price" value="${food.price}">

    <label for="image">Anh mon an</label>
    <input type="file" id="image" name="image" accept=".jpg,.jpeg,.png">

    <button type="submit">Them mon va xem ket qua</button>
</form>
</body>
</html>
