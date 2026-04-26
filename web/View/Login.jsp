<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Đăng Nhập - Atus</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
        <link href="${pageContext.request.contextPath}/CSS/style.css" rel="stylesheet">
        <style>
            .login-wrapper {
                min-height: 100vh;
                display: flex;
                align-items: center;
                background: linear-gradient(135deg, #0f1626 0%, #1e3166 50%, #2b448a 100%);
            }
            .login-card {
                background: #fff;
                border-radius: 12px;
                box-shadow: 0 20px 60px rgba(0,0,0,.3);
                overflow: hidden;
                max-width: 900px;
                width: 100%;
            }
            .login-banner {
                background: linear-gradient(135deg, #2b448a, #1e3166);
                color: #fff;
                padding: 60px 40px;
                display: flex;
                flex-direction: column;
                justify-content: center;
                align-items: center;
                text-align: center;
            }
            .login-banner .logo-box-lg {
                width: 70px; height: 70px;
                background: rgba(255,255,255,.15);
                border: 2px solid rgba(255,255,255,.3);
                display: flex; align-items: center; justify-content: center;
                color: #fff; font-weight: 700; font-size: 1.8rem;
                border-radius: 8px; margin-bottom: 20px;
            }
            .login-banner h3 { font-weight: 700; margin-bottom: 10px; }
            .login-banner p { font-weight: 300; opacity: .85; font-size: .95rem; }
            .login-form { padding: 50px 40px; }
            .login-form h4 { font-weight: 700; color: #333; margin-bottom: 8px; }
            .login-form .subtitle { color: #6c757d; font-size: .9rem; margin-bottom: 30px; }
            .form-floating .form-control {
                border: 1.5px solid #e0e0e0;
                border-radius: 8px;
                font-size: .95rem;
            }
            .form-floating .form-control:focus {
                border-color: #2b448a;
                box-shadow: 0 0 0 3px rgba(43,68,138,.12);
            }
            .btn-primary-custom {
                background: #2b448a; color: #fff; border: none;
                padding: 12px; font-weight: 600; border-radius: 8px;
                font-size: 1rem; width: 100%;
                transition: background .3s;
            }
            .btn-primary-custom:hover { background: #1e3166; color: #fff; }
            .login-link { color: #2b448a; font-weight: 500; text-decoration: none; }
            .login-link:hover { text-decoration: underline; }
            .alert { border-radius: 8px; font-size: .9rem; }
        </style>
    </head>
    <body>
        <div class="login-wrapper">
            <div class="container">
                <div class="row justify-content-center">
                    <div class="col-lg-10">
                        <div class="login-card">
                            <div class="row g-0">
                                <!-- Banner bên trái -->
                                <div class="col-md-5 d-none d-md-block">
                                    <div class="login-banner h-100">
                                        <div class="logo-box-lg">A</div>
                                        <h3>Atus</h3>
                                        <p>Giải Pháp Cao Cấp Nhôm</p>
                                        <hr style="border-color: rgba(255,255,255,.2); width: 60px; margin: 25px auto;">
                                        <p style="font-size: .85rem; opacity: .7;">
                                            Quản lý hệ thống bán hàng nhôm kính chuyên nghiệp.
                                            Đăng nhập để truy cập bảng điều khiển.
                                        </p>
                                    </div>
                                </div>
                                <!-- Form đăng nhập bên phải -->
                                <div class="col-md-7">
                                    <div class="login-form">
                                        <h4><i class="bi bi-box-arrow-in-right me-2"></i>Đăng Nhập</h4>
                                        <p class="subtitle">Nhập tài khoản để tiếp tục sử dụng hệ thống</p>

                                        <!-- Thông báo lỗi -->
                                        <% if (request.getAttribute("error") != null) { %>
                                        <div class="alert alert-danger d-flex align-items-center" role="alert">
                                            <i class="bi bi-exclamation-triangle-fill me-2"></i>
                                            <%= request.getAttribute("error") %>
                                        </div>
                                        <% } %>

                                        <!-- Thông báo thành công (từ trang đăng ký) -->
                                        <% if (request.getAttribute("success") != null) { %>
                                        <div class="alert alert-success d-flex align-items-center" role="alert">
                                            <i class="bi bi-check-circle-fill me-2"></i>
                                            <%= request.getAttribute("success") %>
                                        </div>
                                        <% } %>

                                        <form action="${pageContext.request.contextPath}/Users" method="POST">
                                            <input type="hidden" name="action" value="login">

                                            <div class="form-floating mb-3">
                                                <input type="text" class="form-control" id="username" name="username"
                                                       placeholder="Tên đăng nhập" required>
                                                <label for="username"><i class="bi bi-person me-1"></i> Tên đăng nhập</label>
                                            </div>

                                            <div class="form-floating mb-4">
                                                <input type="password" class="form-control" id="password" name="password"
                                                       placeholder="Mật khẩu" required>
                                                <label for="password"><i class="bi bi-lock me-1"></i> Mật khẩu</label>
                                            </div>

                                            <button type="submit" class="btn btn-primary-custom mb-3">
                                                <i class="bi bi-box-arrow-in-right me-1"></i> Đăng Nhập
                                            </button>

                                            <div class="text-center">
                                                <span style="color: #6c757d; font-size: .9rem;">Chưa có tài khoản?</span>
                                                <a href="${pageContext.request.contextPath}/Users?action=register" class="login-link ms-1">
                                                    Đăng ký ngay
                                                </a>
                                            </div>

                                            <div class="text-center mt-3">
                                                <a href="${pageContext.request.contextPath}/index.jsp"
                                                   style="color: #6c757d; font-size: .85rem; text-decoration: none;">
                                                    <i class="bi bi-arrow-left me-1"></i> Quay về trang chủ
                                                </a>
                                            </div>
                                        </form>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
