<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Chi tiết đơn hàng</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">

    <div class="card shadow">
        <div class="card-header bg-primary text-white">
            <h4>Chi tiết đơn hàng</h4>
        </div>

        <div class="card-body">
            <!-- Hiển thị lỗi -->
            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                        ${error}
                </div>
            </c:if>

            <!-- Hiển thị dữ liệu -->
            <c:if test="${not empty orderId}">
                <p><strong>ID đơn hàng:</strong> ${orderId}</p>
                <p><strong>Thông tin:</strong> ${orderInfo}</p>

                <div class="alert alert-success">
                        ${message}
                </div>
            </c:if>

        </div>
    </div>

</div>

</body>
</html>