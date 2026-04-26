<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Users"%>
<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-custom sticky-top shadow-sm">
    <div class="container">
        <a class="navbar-brand d-flex align-items-center" href="${pageContext.request.contextPath}/index.jsp" style="text-decoration:none;">
            <div class="logo-box me-2">A</div>
            <div>
                <p class="brand-name">Atus</p>
                <p class="brand-sub mb-0">Giải Pháp Cao Cấp Nhôm</p>
            </div>
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navMain">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse justify-content-center" id="navMain">
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">Trang Chủ</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/Products">Sản Phẩm</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/Categories">Danh Mục</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/Orders">Đơn Hàng</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/OrderDetails">Chi Tiết Đơn Hàng</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/Partners">Đối Tác</a></li>
            </ul>
        </div>
        <div class="d-none d-lg-block">
            <%
                Users currentUser = (Users) session.getAttribute("user");
                if (currentUser != null) {
            %>
                <div class="dropdown">
                    <a href="#" class="btn btn-login dropdown-toggle" data-bs-toggle="dropdown" style="text-decoration:none;">
                        <i class="bi bi-person-circle me-1"></i> <%= currentUser.getFullName() %>
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end">
                        <li><span class="dropdown-item-text text-muted" style="font-size:.85rem;">
                            <i class="bi bi-person me-1"></i> <%= currentUser.getUsername() %>
                        </span></li>
                        <li><hr class="dropdown-divider"></li>
                        <li>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/Users?action=logout">
                                <i class="bi bi-box-arrow-right me-1"></i> Đăng Xuất
                            </a>
                        </li>
                    </ul>
                </div>
            <%
                } else {
            %>
                <a href="${pageContext.request.contextPath}/Users?action=login" class="btn btn-login">
                    <i class="bi bi-box-arrow-in-right me-1"></i> Đăng Nhập
                </a>
            <%
                }
            %>
        </div>
    </div>
</nav>
