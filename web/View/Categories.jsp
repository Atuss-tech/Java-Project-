<%-- 
    Document   : Categories
    Created on : Mar 10, 2026, 7:06:13 PM
    Author     : ADMIN
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Categories"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh Mục - Atus</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <!-- Page Header -->
    <section class="page-header">
        <div class="container">
            <h2>Quản Lý Danh Mục</h2>
            <p>Quản lý các nhóm, loại sản phẩm nhôm trong hệ thống</p>
        </div>
    </section>

    <%
        // Lấy dữ liệu từ Controller
        List<Categories> categories = (List<Categories>) request.getAttribute("categories");
    %>

    <!-- Content -->
    <div class="container my-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="fw-bold mb-0">Danh Sách Danh Mục</h4>
            <button class="btn btn-add" data-bs-toggle="modal" data-bs-target="#addCatModal">
                <i class="bi bi-plus-lg me-1"></i> Thêm Danh Mục
            </button>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>Mã DM</th>
                                <th>Tên Danh Mục</th>
                                <th>Mô Tả</th>
                                <th>Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                if (categories != null) {
                                    for (Categories c : categories) {
                            %>
                            <tr>
                                <td><%= c.getCategoryCode() %></td>
                                <td><%= c.getCategoryName() %></td>
                                <td><%= c.getDescription() != null ? c.getDescription() : "" %></td>
                                <td>
                                    <!-- Nút Sửa -->
                                    <button class="btn btn-sm btn-outline-primary"
                                            data-bs-toggle="modal"
                                            data-bs-target="#editCatModal<%= c.getCategoryID() %>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <!-- Nút Xóa -->
                                    <form method="post" action="<%= request.getContextPath() %>/Categories" style="display:inline;"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa danh mục này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="categoryID" value="<%= c.getCategoryID() %>">
                                        <button type="submit" class="btn btn-sm btn-outline-danger">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </td>
                            </tr>

                            <!-- Modal Sửa cho từng danh mục -->
                            <div class="modal fade" id="editCatModal<%= c.getCategoryID() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header" style="background:var(--primary);color:#fff;">
                                            <h5 class="modal-title">Sửa Danh Mục</h5>
                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                                        </div>
                                        <div class="modal-body">
                                            <form method="post" action="<%= request.getContextPath() %>/Categories">
                                                <input type="hidden" name="action" value="update">
                                                <input type="hidden" name="categoryID" value="<%= c.getCategoryID() %>">
                                                <div class="mb-3">
                                                    <label class="form-label">Mã Danh Mục</label>
                                                    <input type="text" class="form-control" name="categoryCode" value="<%= c.getCategoryCode() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Tên Danh Mục</label>
                                                    <input type="text" class="form-control" name="categoryName" value="<%= c.getCategoryName() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Mô Tả</label>
                                                    <textarea class="form-control" rows="3" name="description"><%= c.getDescription() != null ? c.getDescription() : "" %></textarea>
                                                </div>
                                                <button type="submit" class="btn btn-add w-100">Cập Nhật Danh Mục</button>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <%
                                    }
                                }
                            %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <!-- Modal Thêm Danh Mục -->
    <div class="modal fade" id="addCatModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header" style="background:var(--primary);color:#fff;">
                    <h5 class="modal-title">Thêm Danh Mục</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <form method="post" action="<%= request.getContextPath() %>/Categories">
                        <input type="hidden" name="action" value="add">
                        <div class="mb-3">
                            <label class="form-label">Mã Danh Mục</label>
                            <input type="text" class="form-control" name="categoryCode" placeholder="VD: CAT-004" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Tên Danh Mục</label>
                            <input type="text" class="form-control" name="categoryName" placeholder="Tên nhóm sản phẩm" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Mô Tả</label>
                            <textarea class="form-control" rows="3" name="description" placeholder="Mô tả danh mục..."></textarea>
                        </div>
                        <button type="submit" class="btn btn-add w-100">Lưu Danh Mục</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
