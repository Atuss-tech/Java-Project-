<%-- 
    Document   : Products
    Created on : Mar 10, 2026, 7:05:00 PM
    Author     : ADMIN
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Products"%>
<%@page import="model.Categories"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="java.util.Locale"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sản Phẩm - Atus</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <!-- Page Header -->
    <section class="page-header">
        <div class="container">
            <h2>Quản Lý Sản Phẩm Nhôm</h2>
            <p>Tra cứu, thêm mới và quản lý các sản phẩm nhôm trong hệ thống</p>
        </div>
    </section>

    <%
        // Lấy dữ liệu từ Controller
        List<Products> products = (List<Products>) request.getAttribute("products");
        List<Categories> categories = (List<Categories>) request.getAttribute("categories");
        
        // Format số tiền VNĐ
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
    %>

    <!-- Content -->
    <div class="container my-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="fw-bold mb-0">Danh Sách Sản Phẩm</h4>
            <button class="btn btn-add" data-bs-toggle="modal" data-bs-target="#addModal">
                <i class="bi bi-plus-lg me-1"></i> Thêm Sản Phẩm
            </button>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>Mã SP</th>
                                <th>Tên Sản Phẩm</th>
                                <th>Danh Mục</th>
                                <th>Màu Sắc</th>
                                <th>Độ Dày</th>
                                <th>Đơn Vị</th>
                                <th>Giá Lẻ (VNĐ)</th>
                                <th>Giá Sỉ (VNĐ)</th>
                                <th>Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                if (products != null) {
                                    for (Products p : products) {
                                        // Tìm tên danh mục theo categoryID
                                        String catName = "";
                                        if (categories != null) {
                                            for (Categories c : categories) {
                                                if (c.getCategoryID() == p.getCategoryID()) {
                                                    catName = c.getCategoryName();
                                                    break;
                                                }
                                            }
                                        }
                            %>
                            <tr>
                                <td><%= p.getProductCode() %></td>
                                <td><%= p.getProductName() %></td>
                                <td><%= catName %></td>
                                <td><%= p.getColor() %></td>
                                <td><%= p.getThickness() %></td>
                                <td><%= p.getUnit() %></td>
                                <td><%= nf.format(p.getRetailPrice()) %></td>
                                <td><%= nf.format(p.getWholesalePrice()) %></td>
                                <td>
                                    <!-- Nút Sửa - mở modal edit -->
                                    <button class="btn btn-sm btn-outline-primary" 
                                            data-bs-toggle="modal" 
                                            data-bs-target="#editModal<%= p.getProductID() %>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <!-- Nút Xóa -->
                                    <form method="post" action="<%= request.getContextPath() %>/Products" style="display:inline;"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa sản phẩm này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="productID" value="<%= p.getProductID() %>">
                                        <button type="submit" class="btn btn-sm btn-outline-danger">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </td>
                            </tr>

                            <!-- Modal Sửa cho từng sản phẩm -->
                            <div class="modal fade" id="editModal<%= p.getProductID() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header" style="background:var(--primary);color:#fff;">
                                            <h5 class="modal-title">Sửa Sản Phẩm</h5>
                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                                        </div>
                                        <div class="modal-body">
                                            <form method="post" action="<%= request.getContextPath() %>/Products">
                                                <input type="hidden" name="action" value="update">
                                                <input type="hidden" name="productID" value="<%= p.getProductID() %>">
                                                <div class="mb-3">
                                                    <label class="form-label">Mã Sản Phẩm</label>
                                                    <input type="text" class="form-control" name="productCode" value="<%= p.getProductCode() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Tên Sản Phẩm</label>
                                                    <input type="text" class="form-control" name="productName" value="<%= p.getProductName() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Danh Mục</label>
                                                    <select class="form-select" name="categoryID">
                                                        <%
                                                            if (categories != null) {
                                                                for (Categories c : categories) {
                                                        %>
                                                        <option value="<%= c.getCategoryID() %>" <%= (c.getCategoryID() == p.getCategoryID()) ? "selected" : "" %>>
                                                            <%= c.getCategoryName() %>
                                                        </option>
                                                        <%
                                                                }
                                                            }
                                                        %>
                                                    </select>
                                                </div>
                                                <div class="row">
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Màu Sắc</label>
                                                        <input type="text" class="form-control" name="color" value="<%= p.getColor() %>">
                                                    </div>
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Độ Dày</label>
                                                        <input type="text" class="form-control" name="thickness" value="<%= p.getThickness() %>">
                                                    </div>
                                                </div>
                                                <div class="row">
                                                    <div class="col-4 mb-3">
                                                        <label class="form-label">Đơn Vị</label>
                                                        <input type="text" class="form-control" name="unit" value="<%= p.getUnit() %>">
                                                    </div>
                                                    <div class="col-4 mb-3">
                                                        <label class="form-label">Trọng Lượng</label>
                                                        <input type="number" step="0.01" class="form-control" name="weightPerUnit" value="<%= p.getWeightPerUnit() %>">
                                                    </div>
                                                </div>
                                                <div class="row">
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Giá Lẻ (VNĐ)</label>
                                                        <input type="text" class="form-control" name="retailPrice" value="<%= (long) p.getRetailPrice() %>">
                                                    </div>
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Giá Sỉ (VNĐ)</label>
                                                        <input type="text" class="form-control" name="wholesalePrice" value="<%= (long) p.getWholesalePrice() %>">
                                                    </div>
                                                </div>
                                                <button type="submit" class="btn btn-add w-100">Cập Nhật Sản Phẩm</button>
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

    <!-- Modal Thêm Sản Phẩm -->
    <div class="modal fade" id="addModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header" style="background:var(--primary);color:#fff;">
                    <h5 class="modal-title">Thêm Sản Phẩm Nhôm</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <form method="post" action="<%= request.getContextPath() %>/Products">
                        <input type="hidden" name="action" value="add">
                        <div class="mb-3">
                            <label class="form-label">Mã Sản Phẩm</label>
                            <input type="text" class="form-control" name="productCode" placeholder="VD: AL-6063-005" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Tên Sản Phẩm</label>
                            <input type="text" class="form-control" name="productName" placeholder="Tên thanh nhôm" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Danh Mục</label>
                            <select class="form-select" name="categoryID" required>
                                <option value="">Chọn danh mục...</option>
                                <%
                                    if (categories != null) {
                                        for (Categories c : categories) {
                                %>
                                <option value="<%= c.getCategoryID() %>"><%= c.getCategoryName() %></option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>
                        <div class="row">
                            <div class="col-6 mb-3">
                                <label class="form-label">Màu Sắc</label>
                                <input type="text" class="form-control" name="color" placeholder="Bạc, Đen, Nâu...">
                            </div>
                            <div class="col-6 mb-3">
                                <label class="form-label">Độ Dày</label>
                                <input type="text" class="form-control" name="thickness" placeholder="1.2mm, 2.0mm...">
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-4 mb-3">
                                <label class="form-label">Đơn Vị</label>
                                <input type="text" class="form-control" name="unit" placeholder="Mét, Kg..." value="Mét">
                            </div>
                            <div class="col-4 mb-3">
                                <label class="form-label">Trọng Lượng</label>
                                <input type="number" step="0.01" class="form-control" name="weightPerUnit" placeholder="0.0" value="0">
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-6 mb-3">
                                <label class="form-label">Giá Lẻ (VNĐ)</label>
                                <input type="text" class="form-control" name="retailPrice" placeholder="VD: 140000" required>
                            </div>
                            <div class="col-6 mb-3">
                                <label class="form-label">Giá Sỉ (VNĐ)</label>
                                <input type="text" class="form-control" name="wholesalePrice" placeholder="VD: 120000" required>
                            </div>
                        </div>
                        <button type="submit" class="btn btn-add w-100">Lưu Sản Phẩm</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>