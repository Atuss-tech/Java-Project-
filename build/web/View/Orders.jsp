<%-- 
    Document   : Orders
    Created on : Mar 10, 2026, 7:05:24 PM
    Author     : ADMIN
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Orders"%>
<%@page import="model.Partners"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.util.Locale"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đơn Hàng - Atus</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <!-- Page Header -->
    <section class="page-header">
        <div class="container">
            <h2>Quản Lý Đơn Hàng</h2>
            <p>Theo dõi đơn nhập hàng, xuất hàng và tình trạng thanh toán</p>
        </div>
    </section>

    <%
        List<Orders> orders = (List<Orders>) request.getAttribute("orders");
        List<Partners> partners = (List<Partners>) request.getAttribute("partners");
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
        SimpleDateFormat sdfDisplay = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfInput = new SimpleDateFormat("yyyy-MM-dd");
    %>

    <!-- Content -->
    <div class="container my-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="fw-bold mb-0">Danh Sách Đơn Hàng</h4>
            <button class="btn btn-add" data-bs-toggle="modal" data-bs-target="#addOrderModal">
                <i class="bi bi-plus-lg me-1"></i> Tạo Đơn Hàng
            </button>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>Mã ĐH</th>
                                <th>Đối Tác</th>
                                <th>Loại</th>
                                <th>Ngày Lập</th>
                                <th>Tổng Tiền</th>
                                <th>CK (%)</th>
                                <th>Thành Tiền</th>
                                <th>Đã Thanh Toán</th>
                                <th>Còn Nợ</th>
                                <th>Ghi Chú</th>
                                <th>Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                if (orders != null) {
                                    for (Orders o : orders) {
                                        // Tìm tên đối tác
                                        String partnerName = "";
                                        if (partners != null) {
                                            for (Partners pt : partners) {
                                                if (pt.getPartnerID() == o.getPartnerID()) {
                                                    partnerName = pt.getPartnerName();
                                                    break;
                                                }
                                            }
                                        }

                                        // Tính thành tiền sau chiết khấu
                                        double finalAmount = o.getTotalAmount() - (o.getTotalAmount() * o.getDiscount() / 100);
                                        // Tính còn nợ
                                        double remaining = finalAmount - o.getPaidAmount();

                                        // Badge loại đơn
                                        String typeBadge, typeLabel;
                                        if ("Xuất".equals(o.getOrderType()) || "Bán".equals(o.getOrderType())) {
                                            typeBadge = "bg-success";
                                            typeLabel = "Xuất";
                                        } else {
                                            typeBadge = "bg-info";
                                            typeLabel = "Nhập";
                                        }

                                        // Badge thanh toán
                                        String payBadge;
                                        String payLabel;
                                        if (remaining <= 0) {
                                            payBadge = "bg-success";
                                            payLabel = "Đã thanh toán đủ";
                                        } else if (o.getPaidAmount() > 0) {
                                            payBadge = "bg-warning text-dark";
                                            payLabel = "Thanh toán một phần";
                                        } else {
                                            payBadge = "bg-danger";
                                            payLabel = "Chưa thanh toán";
                                        }
                            %>
                            <tr>
                                <td><%= o.getOrderCode() %></td>
                                <td><%= partnerName %></td>
                                <td><span class="badge <%= typeBadge %>"><i class="bi bi-<%= "Xuất".equals(typeLabel) ? "box-arrow-up" : "box-arrow-in-down" %> me-1"></i><%= typeLabel %></span></td>
                                <td><%= o.getOrderDate() != null ? sdfDisplay.format(o.getOrderDate()) : "" %></td>
                                <td><%= nf.format(o.getTotalAmount()) %></td>
                                <td><%= o.getDiscount() %>%</td>
                                <td class="fw-bold"><%= nf.format(finalAmount) %></td>
                                <td><span class="badge <%= payBadge %>"><%= payLabel %></span><br><small><%= nf.format(o.getPaidAmount()) %> VNĐ</small></td>
                                <td class="<%= remaining > 0 ? "text-danger fw-bold" : "text-success" %>">
                                    <%= remaining > 0 ? nf.format(remaining) : "0" %>
                                </td>
                                <td><%= o.getNote() != null ? o.getNote() : "" %></td>
                                <td>
                                    <button class="btn btn-sm btn-outline-primary"
                                            data-bs-toggle="modal"
                                            data-bs-target="#editOrderModal<%= o.getOrderID() %>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <form method="post" action="<%= request.getContextPath() %>/Orders" style="display:inline;"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa đơn hàng này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="orderID" value="<%= o.getOrderID() %>">
                                        <button type="submit" class="btn btn-sm btn-outline-danger">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </td>
                            </tr>

                            <!-- Modal Sửa -->
                            <div class="modal fade" id="editOrderModal<%= o.getOrderID() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header" style="background:var(--primary);color:#fff;">
                                            <h5 class="modal-title">Sửa Đơn Hàng - <%= o.getOrderCode() %></h5>
                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                                        </div>
                                        <div class="modal-body">
                                            <form method="post" action="<%= request.getContextPath() %>/Orders">
                                                <input type="hidden" name="action" value="update">
                                                <input type="hidden" name="orderID" value="<%= o.getOrderID() %>">
                                                <div class="mb-3">
                                                    <label class="form-label">Mã Đơn Hàng</label>
                                                    <input type="text" class="form-control" name="orderCode" value="<%= o.getOrderCode() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Đối Tác</label>
                                                    <select class="form-select" name="partnerID">
                                                        <%
                                                            if (partners != null) {
                                                                for (Partners pt : partners) {
                                                        %>
                                                        <option value="<%= pt.getPartnerID() %>" <%= (pt.getPartnerID() == o.getPartnerID()) ? "selected" : "" %>>
                                                            <%= pt.getPartnerName() %>
                                                        </option>
                                                        <%
                                                                }
                                                            }
                                                        %>
                                                    </select>
                                                </div>
                                                <div class="row">
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Loại Đơn</label>
                                                        <select class="form-select" name="orderType">
                                                            <option value="Nhập" <%= "Nhập".equals(o.getOrderType()) ? "selected" : "" %>>Nhập hàng</option>
                                                            <option value="Xuất" <%= ("Xuất".equals(o.getOrderType()) || "Bán".equals(o.getOrderType())) ? "selected" : "" %>>Xuất hàng (Bán)</option>
                                                        </select>
                                                    </div>
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Ngày Lập</label>
                                                        <input type="date" class="form-control" name="orderDate" 
                                                               value="<%= o.getOrderDate() != null ? sdfInput.format(o.getOrderDate()) : "" %>">
                                                    </div>
                                                </div>
                                                <div class="row">
                                                    <div class="col-4 mb-3">
                                                        <label class="form-label">Tổng Tiền</label>
                                                        <input type="text" class="form-control" name="totalAmount" value="<%= (long) o.getTotalAmount() %>">
                                                    </div>
                                                    <div class="col-4 mb-3">
                                                        <label class="form-label">Chiết Khấu (%)</label>
                                                        <input type="number" step="0.1" class="form-control" name="discount" value="<%= o.getDiscount() %>">
                                                    </div>
                                                    <div class="col-4 mb-3">
                                                        <label class="form-label">Đã TT (VNĐ)</label>
                                                        <input type="text" class="form-control" name="paidAmount" value="<%= (long) o.getPaidAmount() %>">
                                                    </div>
                                                </div>
                                                <div class="mb-3 p-2 rounded" style="background:#f0f2f8;">
                                                    <small class="text-muted">Thành tiền sau CK: <strong><%= nf.format(finalAmount) %> VNĐ</strong> | Còn nợ: <strong class="text-danger"><%= nf.format(remaining > 0 ? remaining : 0) %> VNĐ</strong></small>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Ghi Chú</label>
                                                    <textarea class="form-control" rows="2" name="note"><%= o.getNote() != null ? o.getNote() : "" %></textarea>
                                                </div>
                                                <button type="submit" class="btn btn-add w-100">Cập Nhật Đơn Hàng</button>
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

    <!-- Modal Tạo Đơn Hàng -->
    <div class="modal fade" id="addOrderModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header" style="background:var(--primary);color:#fff;">
                    <h5 class="modal-title">Tạo Đơn Hàng Mới</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <form method="post" action="<%= request.getContextPath() %>/Orders">
                        <input type="hidden" name="action" value="add">
                        <div class="mb-3">
                            <label class="form-label">Mã Đơn Hàng</label>
                            <input type="text" class="form-control" name="orderCode" placeholder="VD: HD-1004" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Đối Tác</label>
                            <select class="form-select" name="partnerID" required>
                                <option value="">Chọn đối tác...</option>
                                <%
                                    if (partners != null) {
                                        for (Partners pt : partners) {
                                %>
                                <option value="<%= pt.getPartnerID() %>"><%= pt.getPartnerName() %></option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>
                        <div class="row">
                            <div class="col-6 mb-3">
                                <label class="form-label">Loại Đơn</label>
                                <select class="form-select" name="orderType">
                                    <option value="Nhập">Nhập hàng</option>
                                    <option value="Xuất">Xuất hàng (Bán)</option>
                                </select>
                            </div>
                            <div class="col-6 mb-3">
                                <label class="form-label">Ngày Lập</label>
                                <input type="date" class="form-control" name="orderDate" required>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-4 mb-3">
                                <label class="form-label">Tổng Tiền (VNĐ)</label>
                                <input type="text" class="form-control" name="totalAmount" placeholder="45000000" required>
                            </div>
                            <div class="col-4 mb-3">
                                <label class="form-label">Chiết Khấu (%)</label>
                                <input type="number" step="0.1" class="form-control" name="discount" value="0" min="0" max="100">
                            </div>
                            <div class="col-4 mb-3">
                                <label class="form-label">Đã TT (VNĐ)</label>
                                <input type="text" class="form-control" name="paidAmount" placeholder="0" value="0">
                            </div>
                        </div>
                        <div class="mb-3 p-2 rounded" style="background:#f0f2f8;">
                            <small class="text-muted">
                                <i class="bi bi-info-circle me-1"></i>
                                <strong>Thành tiền</strong> = Tổng tiền - (Tổng tiền × CK%)<br>
                                <strong>Còn nợ</strong> = Thành tiền - Đã thanh toán
                            </small>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Ghi Chú</label>
                            <textarea class="form-control" rows="2" name="note" placeholder="Ghi chú thêm..."></textarea>
                        </div>
                        <button type="submit" class="btn btn-add w-100">Tạo Đơn Hàng</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>