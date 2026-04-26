<%-- 
    Document   : OrderDetails
    Created on : Mar 10, 2026, 7:05:52 PM
    Author     : ADMIN
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.OrderDetails"%>
<%@page import="model.Orders"%>
<%@page import="model.Products"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="java.util.Locale"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi Tiết Đơn Hàng - Atus</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <!-- Page Header -->
    <section class="page-header">
        <div class="container">
            <h2>Chi Tiết Đơn Hàng</h2>
            <p>Quản lý các dòng sản phẩm trong từng đơn hàng</p>
        </div>
    </section>

    <%
        List<OrderDetails> orderDetails = (List<OrderDetails>) request.getAttribute("orderDetails");
        List<Orders> orders = (List<Orders>) request.getAttribute("orders");
        List<Products> products = (List<Products>) request.getAttribute("products");
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
    %>

    <!-- Content -->
    <div class="container my-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="fw-bold mb-0">Danh Sách Chi Tiết Đơn Hàng</h4>
            <button class="btn btn-add" data-bs-toggle="modal" data-bs-target="#addODModal">
                <i class="bi bi-plus-lg me-1"></i> Thêm Chi Tiết
            </button>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Mã Đơn Hàng</th>
                                <th>Sản Phẩm</th>
                                <th>Số Lượng</th>
                                <th>Đơn Giá (VNĐ)</th>
                                <th>Thành Tiền (VNĐ)</th>
                                <th>Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                if (orderDetails != null) {
                                    for (OrderDetails od : orderDetails) {
                                        // Tìm mã đơn hàng
                                        String orderCode = "";
                                        if (orders != null) {
                                            for (Orders o : orders) {
                                                if (o.getOrderID() == od.getOrderID()) {
                                                    orderCode = o.getOrderCode();
                                                    break;
                                                }
                                            }
                                        }
                                        // Tìm tên sản phẩm
                                        String productName = "";
                                        if (products != null) {
                                            for (Products p : products) {
                                                if (p.getProductID() == od.getProductID()) {
                                                    productName = p.getProductName();
                                                    break;
                                                }
                                            }
                                        }
                            %>
                            <tr>
                                <td><%= od.getOrderDetailID() %></td>
                                <td><span class="badge bg-primary"><%= orderCode %></span></td>
                                <td><%= productName %></td>
                                <td><%= od.getQuantity() %></td>
                                <td><%= nf.format(od.getUnitPrice()) %></td>
                                <td class="fw-bold"><%= nf.format(od.getSubTotal()) %></td>
                                <td>
                                    <button class="btn btn-sm btn-outline-primary"
                                            data-bs-toggle="modal"
                                            data-bs-target="#editODModal<%= od.getOrderDetailID() %>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <form method="post" action="<%= request.getContextPath() %>/OrderDetails" style="display:inline;"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa dòng này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="orderDetailID" value="<%= od.getOrderDetailID() %>">
                                        <button type="submit" class="btn btn-sm btn-outline-danger">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </td>
                            </tr>

                            <!-- Modal Sửa -->
                            <div class="modal fade" id="editODModal<%= od.getOrderDetailID() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header" style="background:var(--primary);color:#fff;">
                                            <h5 class="modal-title">Sửa Chi Tiết Đơn Hàng</h5>
                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                                        </div>
                                        <div class="modal-body">
                                            <form method="post" action="<%= request.getContextPath() %>/OrderDetails">
                                                <input type="hidden" name="action" value="update">
                                                <input type="hidden" name="orderDetailID" value="<%= od.getOrderDetailID() %>">
                                                <div class="mb-3">
                                                    <label class="form-label">Đơn Hàng</label>
                                                    <select class="form-select" name="orderID">
                                                        <%
                                                            if (orders != null) {
                                                                for (Orders o : orders) {
                                                        %>
                                                        <option value="<%= o.getOrderID() %>" <%= (o.getOrderID() == od.getOrderID()) ? "selected" : "" %>>
                                                            <%= o.getOrderCode() %>
                                                        </option>
                                                        <%
                                                                }
                                                            }
                                                        %>
                                                    </select>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Sản Phẩm</label>
                                                    <select class="form-select" name="productID">
                                                        <%
                                                            if (products != null) {
                                                                for (Products p : products) {
                                                        %>
                                                        <option value="<%= p.getProductID() %>" <%= (p.getProductID() == od.getProductID()) ? "selected" : "" %>>
                                                            <%= p.getProductName() %> (<%= p.getProductCode() %>)
                                                        </option>
                                                        <%
                                                                }
                                                            }
                                                        %>
                                                    </select>
                                                </div>
                                                <div class="row">
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Số Lượng</label>
                                                        <input type="number" class="form-control" name="quantity" value="<%= od.getQuantity() %>" min="1">
                                                    </div>
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Đơn Giá (VNĐ)</label>
                                                        <input type="text" class="form-control" name="unitPrice" value="<%= (long) od.getUnitPrice() %>">
                                                    </div>
                                                </div>
                                                <div class="mb-3 p-2 rounded" style="background:#f0f2f8;">
                                                    <small class="text-muted">Thành tiền hiện tại: <strong><%= nf.format(od.getSubTotal()) %> VNĐ</strong></small><br>
                                                    <small class="text-muted"><i class="bi bi-info-circle"></i> Thành tiền = Số lượng × Đơn giá (tự tính khi lưu)</small>
                                                </div>
                                                <button type="submit" class="btn btn-add w-100">Cập Nhật</button>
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

    <!-- Modal Thêm Chi Tiết -->
    <div class="modal fade" id="addODModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header" style="background:var(--primary);color:#fff;">
                    <h5 class="modal-title">Thêm Chi Tiết Đơn Hàng</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <form method="post" action="<%= request.getContextPath() %>/OrderDetails">
                        <input type="hidden" name="action" value="add">
                        <div class="mb-3">
                            <label class="form-label">Đơn Hàng</label>
                            <select class="form-select" name="orderID" required>
                                <option value="">Chọn đơn hàng...</option>
                                <%
                                    if (orders != null) {
                                        for (Orders o : orders) {
                                %>
                                <option value="<%= o.getOrderID() %>"><%= o.getOrderCode() %></option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Sản Phẩm</label>
                            <select class="form-select" name="productID" required>
                                <option value="">Chọn sản phẩm...</option>
                                <%
                                    if (products != null) {
                                        for (Products p : products) {
                                %>
                                <option value="<%= p.getProductID() %>"><%= p.getProductName() %> (<%= p.getProductCode() %>)</option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>
                        <div class="row">
                            <div class="col-6 mb-3">
                                <label class="form-label">Số Lượng</label>
                                <input type="number" class="form-control" name="quantity" min="1" value="1" required>
                            </div>
                            <div class="col-6 mb-3">
                                <label class="form-label">Đơn Giá (VNĐ)</label>
                                <input type="text" class="form-control" name="unitPrice" placeholder="VD: 140000" required>
                            </div>
                        </div>
                        <div class="mb-3 p-2 rounded" style="background:#f0f2f8;">
                            <small class="text-muted"><i class="bi bi-info-circle"></i> <strong>Thành tiền</strong> = Số lượng × Đơn giá (tự động tính khi lưu)</small>
                        </div>
                        <button type="submit" class="btn btn-add w-100">Lưu Chi Tiết</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>