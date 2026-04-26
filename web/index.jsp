<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html lang="vi">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Atus - Giải Pháp Nhôm Cao Cấp</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="CSS/style.css">
    </head>

    <body>

        <jsp:include page="View/header.jsp" />

        <!-- Hero -->
        <section class="hero">
            <div class="container">
                <div class="row">
                    <div class="col-lg-8">
                        <h1>Nhôm Cao Cấp &amp;<br>Giải Pháp Nhôm Cao Cấp</h1>
                        <p>Giá trực tiếp từ nhà máy cho bán sỉ và bán lẻ</p>
                        <div class="d-flex flex-wrap gap-3">
                            <a href="View/Categories.jsp" class="btn btn-hero-light">Xem Danh Mục <i
                                    class="bi bi-arrow-right ms-1"></i></a>
                            <a href="View/Partners.jsp" class="btn btn-hero-outline">Liên Hệ Kinh Doanh</a>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <!-- Danh Mục Sản Phẩm -->
        <section class="py-5" style="background:#fff;">
            <div class="container">
                <div class="text-center mb-5">
                    <h2 class="section-title">Danh Mục Sản Phẩm</h2>
                    <p class="section-sub">Khám phá các giải pháp nhôm toàn diện của chúng tôi</p>
                </div>
                <div class="row g-4">
                    <div class="col-md-4">
                        <div class="cat-card">
                            <div class="icon-box"><i class="bi bi-building"></i></div>
                            <h5>Nhôm Kiến Trúc</h5>
                            <p>Khung cửa sổ, tường kính cao cấp, hệ mặt dựng cho các công trình xây dựng hiện đại.</p>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="cat-card">
                            <div class="icon-box"><i class="bi bi-layers"></i></div>
                            <h5>Thanh Nhôm Công Nghiệp</h5>
                            <p>Thanh nhôm khuân ép định hình cho sản xuất, tự động hóa và ứng dụng kết cấu.</p>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="cat-card">
                            <div class="icon-box"><i class="bi bi-wrench"></i></div>
                            <h5>Gia Công Theo Yêu Cầu</h5>
                            <p>Dịch vụ cắt gọt CNC và gia công chính xác theo bản vẽ kỹ thuật của bạn.</p>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <!-- Sản Phẩm Nổi Bật -->
        <section class="py-5" style="background:var(--bg-light);">
            <div class="container">
                <div class="d-flex justify-content-between align-items-end mb-4">
                    <div>
                        <h2 class="section-title">Sản Phẩm Nổi Bật</h2>
                        <p class="mb-0 text-muted">Nhôm chất lượng cao, có sẵn và sẵn sàng giao hàng</p>
                    </div>
                    <a href="View/Products.jsp" class="view-all d-none d-sm-inline">Xem tất cả <i
                            class="bi bi-arrow-right"></i></a>
                </div>
                <div class="row g-4">
                    <div class="col-lg-3 col-md-6">
                        <div class="prod-card">
                            <div class="prod-img">
                                <span class="badge-stock">Còn hàng</span>
                                <img src="IMG/prod1.jpg" alt="Khung cửa sổ">
                            </div>
                            <div class="prod-body">
                                <h5 class="prod-title">Thanh Nhôm 6063-T5 Khung Cửa</h5>
                                <p class="prod-code">AL-6063-001</p>
                                <div class="prod-tags"><span>Bạc Anod</span><span>2.0mm</span><span>mét</span></div>
                                <p class="prod-price-label">Giá Bán Lẻ</p>
                                <p class="prod-price">250.000₫<small>/mét</small></p>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-3 col-md-6">
                        <div class="prod-card">
                            <div class="prod-img">
                                <span class="badge-stock">Còn hàng</span>
                                <img src="IMG/prod2.jpg" alt="Thanh kết cấu">
                            </div>
                            <div class="prod-body">
                                <h5 class="prod-title">Thanh Nhôm 6061-T6 Kết Cấu</h5>
                                <p class="prod-code">AL-6061-002</p>
                                <div class="prod-tags"><span>Nguyên bản</span><span>3.5mm</span><span>mét</span></div>
                                <p class="prod-price-label">Giá Bán Lẻ</p>
                                <p class="prod-price">375.000₫<small>/mét</small></p>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-3 col-md-6">
                        <div class="prod-card">
                            <div class="prod-img">
                                <span class="badge-stock">Còn hàng</span>
                                <img src="IMG/prod3.jpg" alt="Tường kính">
                            </div>
                            <div class="prod-body">
                                <h5 class="prod-title">Thanh Nhôm 6060 Tường Kính</h5>
                                <p class="prod-code">AL-6060-003</p>
                                <div class="prod-tags"><span>Sơn đen</span><span>2.5mm</span><span>mét</span></div>
                                <p class="prod-price-label">Giá Bán Lẻ</p>
                                <p class="prod-price">440.000₫<small>/mét</small></p>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-3 col-md-6">
                        <div class="prod-card">
                            <div class="prod-img">
                                <span class="badge-stock">Còn hàng</span>
                                <img src="IMG/prod4.jpg" alt="Thanh góc">
                            </div>
                            <div class="prod-body">
                                <h5 class="prod-title">Thanh Nhôm 5052-H32 Góc</h5>
                                <p class="prod-code">AL-5052-004</p>
                                <div class="prod-tags"><span>Tự nhiên</span><span>4.0mm</span><span>mét</span></div>
                                <p class="prod-price-label">Giá Bán Lẻ</p>
                                <p class="prod-price">305.000₫<small>/mét</small></p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <jsp:include page="View/footer.jsp" />


        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>