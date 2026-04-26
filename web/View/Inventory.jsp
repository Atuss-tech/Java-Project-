<%-- 
    Document   : Inventory
    Created on : Mar 10, 2026, 7:05:44 PM
    Author     : ADMIN
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tồn Kho - Atus</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="../CSS/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <!-- Page Header -->
    <section class="page-header">
        <div class="container">
            <h2>Quản Lý Tồn Kho</h2>
            <p>Theo dõi số lượng tồn kho và cập nhật hàng hóa</p>
        </div>
    </section>

    <!-- Content -->
    <div class="container my-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="fw-bold mb-0">Bảng Tồn Kho</h4>
        </div>

        <!-- Summary Cards -->
        <div class="row g-3 mb-4">
            <div class="col-md-4">
                <div class="card border-0 shadow-sm p-3 text-center">
                    <h6 class="text-muted mb-1">Tổng Mặt Hàng</h6>
                    <h3 class="fw-bold" style="color:var(--primary);">24</h3>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card border-0 shadow-sm p-3 text-center">
                    <h6 class="text-muted mb-1">Sắp Hết Hàng</h6>
                    <h3 class="fw-bold text-warning">3</h3>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card border-0 shadow-sm p-3 text-center">
                    <h6 class="text-muted mb-1">Hết Hàng</h6>
                    <h3 class="fw-bold text-danger">1</h3>
                </div>
            </div>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>Mã SP</th>
                                <th>Tên Sản Phẩm</th>
                                <th>Số Lượng Tồn</th>
                                <th>Trạng Thái</th>
                                <th>Cập Nhật Lần Cuối</th>
                                <th>Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>AL-6063-001</td>
                                <td>Thanh Nhôm 6063-T5 Khung Cửa</td>
                                <td>450</td>
                                <td><span class="badge bg-success">Đủ hàng</span></td>
                                <td>10/03/2026</td>
                                <td><button class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i> Cập nhật</button></td>
                            </tr>
                            <tr>
                                <td>AL-6061-002</td>
                                <td>Thanh Nhôm 6061-T6 Kết Cấu</td>
                                <td>120</td>
                                <td><span class="badge bg-success">Đủ hàng</span></td>
                                <td>09/03/2026</td>
                                <td><button class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i> Cập nhật</button></td>
                            </tr>
                            <tr>
                                <td>AL-6060-003</td>
                                <td>Thanh Nhôm 6060 Tường Kính</td>
                                <td>15</td>
                                <td><span class="badge bg-warning text-dark">Sắp hết</span></td>
                                <td>08/03/2026</td>
                                <td><button class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i> Cập nhật</button></td>
                            </tr>
                            <tr>
                                <td>AL-5052-004</td>
                                <td>Thanh Nhôm 5052-H32 Góc</td>
                                <td>0</td>
                                <td><span class="badge bg-danger">Hết hàng</span></td>
                                <td>07/03/2026</td>
                                <td><button class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i> Cập nhật</button></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>