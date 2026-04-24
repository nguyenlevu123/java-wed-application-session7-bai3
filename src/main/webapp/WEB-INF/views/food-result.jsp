<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bai 3 - Food Result</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .message { color: #0a7d35; }
    </style>
</head>
<body>
<h2>Ket qua them mon an</h2>
<p class="message">${message}</p>
<p>Luong bai 3 da dung tai day, khong redirect sang trang chi tiet.</p>
<p>ID: ${food.id}</p>
<p>Ten mon: ${food.name}</p>
<p>Danh muc: ${food.category}</p>
<p>Gia tien: ${food.price}</p>
<p>Ten file goc: ${food.imageOriginalName}</p>
<p>Ten file luu tren server: ${food.imageStoredName}</p>
<p>Duong dan vat ly: ${food.imagePath}</p>
<p>Tong so mon trong bo nho: ${totalFoods}</p>
</body>
</html>
