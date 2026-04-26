<%-- 
    Document   : Partners
    Created on : Mar 10, 2026, 7:05:38 PM
    Author     : ADMIN
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Partners"%>
<%@page import="java.text.NumberFormat"%>
<%@page import="java.util.Locale"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đối Tác - Atus</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.0/font/bootstrap-icons.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <!-- Page Header -->
    <section class="page-header">
        <div class="container">
            <h2>Quản Lý Đối Tác</h2>
            <p>Quản lý khách hàng, nhà cung cấp và tình trạng công nợ</p>
        </div>
    </section>

    <%
        List<Partners> partners = (List<Partners>) request.getAttribute("partners");
        NumberFormat nf = NumberFormat.getInstance(new Locale("vi", "VN"));
    %>
    
    <%!
        // Hàm chuyển số thành tên loại đối tác
        public String getTypeName(String type) {
            if ("1".equals(type)) return "Khách hàng";
            if ("2".equals(type)) return "Nhà cung cấp";
            if ("3".equals(type)) return "Cả hai";
            return type;
        }
        // Hàm lấy badge color
        public String getTypeBadge(String type) {
            if ("1".equals(type)) return "bg-success";
            if ("2".equals(type)) return "bg-info";
            if ("3".equals(type)) return "bg-warning text-dark";
            return "bg-secondary";
        }
    %>

    <!-- Content -->
    <div class="container my-5">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h4 class="fw-bold mb-0">Danh Sách Đối Tác</h4>
            <button class="btn btn-add" data-bs-toggle="modal" data-bs-target="#addPartnerModal">
                <i class="bi bi-plus-lg me-1"></i> Thêm Đối Tác
            </button>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>Mã ĐT</th>
                                <th>Tên Đối Tác</th>
                                <th>Loại</th>
                                <th>Số Điện Thoại</th>
                                <th>Địa Chỉ</th>
                                <th>Công Nợ (VNĐ)</th>
                                <th>Thao Tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                if (partners != null) {
                                    for (Partners p : partners) {
                                        String debtClass = p.getCurrentDebt() > 0 ? "text-danger fw-bold" : "text-success";
                            %>
                            <tr>
                                <td><%= p.getPartnerCode() %></td>
                                <td><%= p.getPartnerName() %></td>
                                <td><span class="badge <%= getTypeBadge(p.getPartnerType()) %>"><%= getTypeName(p.getPartnerType()) %></span></td>
                                <td><%= p.getPhone() != null ? p.getPhone() : "" %></td>
                                <td><%= p.getAddress() != null ? p.getAddress() : "" %></td>
                                <td class="<%= debtClass %>">
                                    <%= p.getCurrentDebt() > 0 ? nf.format(p.getCurrentDebt()) : "0" %>
                                </td>
                                <td>
                                    <button class="btn btn-sm btn-outline-primary"
                                            data-bs-toggle="modal"
                                            data-bs-target="#editPartnerModal<%= p.getPartnerID() %>">
                                        <i class="bi bi-pencil"></i>
                                    </button>
                                    <form method="post" action="<%= request.getContextPath() %>/Partners" style="display:inline;"
                                          onsubmit="return confirm('Bạn có chắc muốn xóa đối tác này?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="partnerID" value="<%= p.getPartnerID() %>">
                                        <button type="submit" class="btn btn-sm btn-outline-danger">
                                            <i class="bi bi-trash"></i>
                                        </button>
                                    </form>
                                </td>
                            </tr>

                            <!-- Modal Sửa -->
                            <div class="modal fade" id="editPartnerModal<%= p.getPartnerID() %>" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header" style="background:var(--primary);color:#fff;">
                                            <h5 class="modal-title">Sửa Đối Tác - <%= p.getPartnerName() %></h5>
                                            <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                                        </div>
                                        <div class="modal-body">
                                            <form method="post" action="<%= request.getContextPath() %>/Partners">
                                                <input type="hidden" name="action" value="update">
                                                <input type="hidden" name="partnerID" value="<%= p.getPartnerID() %>">
                                                <div class="mb-3">
                                                    <label class="form-label">Mã Đối Tác</label>
                                                    <input type="text" class="form-control" name="partnerCode" value="<%= p.getPartnerCode() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Tên Đối Tác</label>
                                                    <input type="text" class="form-control" name="partnerName" value="<%= p.getPartnerName() %>">
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Loại Đối Tác</label>
                                                    <select class="form-select" name="partnerType">
                                                        <option value="1" <%= "1".equals(p.getPartnerType()) ? "selected" : "" %>>Khách hàng</option>
                                                        <option value="2" <%= "2".equals(p.getPartnerType()) ? "selected" : "" %>>Nhà cung cấp</option>
                                                        <option value="3" <%= "3".equals(p.getPartnerType()) ? "selected" : "" %>>Cả hai</option>
                                                    </select>
                                                </div>
                                                <div class="row">
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Số Điện Thoại</label>
                                                        <input type="text" class="form-control" name="phone" value="<%= p.getPhone() != null ? p.getPhone() : "" %>">
                                                    </div>
                                                    <div class="col-6 mb-3">
                                                        <label class="form-label">Công Nợ (VNĐ)</label>
                                                        <input type="text" class="form-control" name="currentDebt" value="<%= (long) p.getCurrentDebt() %>">
                                                    </div>
                                                </div>
                                                <div class="mb-3">
                                                    <label class="form-label">Địa Chỉ</label>
                                                    <input type="text" class="form-control" name="address" value="<%= p.getAddress() != null ? p.getAddress() : "" %>">
                                                </div>
                                                <button type="submit" class="btn btn-add w-100">Cập Nhật Đối Tác</button>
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

    <!-- Modal Thêm Đối Tác -->
    <div class="modal fade" id="addPartnerModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header" style="background:var(--primary);color:#fff;">
                    <h5 class="modal-title">Thêm Đối Tác Mới</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <form method="post" action="<%= request.getContextPath() %>/Partners">
                        <input type="hidden" name="action" value="add">
                        <div class="mb-3">
                            <label class="form-label">Mã Đối Tác</label>
                            <input type="text" class="form-control" name="partnerCode" placeholder="VD: KH-004" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Tên Đối Tác</label>
                            <input type="text" class="form-control" name="partnerName" placeholder="Tên công ty / cá nhân" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Loại Đối Tác</label>
                            <select class="form-select" name="partnerType" required>
                                <option value="">Chọn loại...</option>
                                <option value="1">Khách hàng</option>
                                <option value="2">Nhà cung cấp</option>
                                <option value="3">Cả hai</option>
                            </select>
                        </div>
                        <div class="row">
                            <div class="col-6 mb-3">
                                <label class="form-label">Số Điện Thoại</label>
                                <input type="text" class="form-control" name="phone" placeholder="0912 345 678">
                            </div>
                            <div class="col-6 mb-3">
                                <label class="form-label">Công Nợ (VNĐ)</label>
                                <input type="text" class="form-control" name="currentDebt" value="0" placeholder="0">
                            </div>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Địa Chỉ</label>
                            <input type="text" class="form-control" name="address" placeholder="Địa chỉ đối tác">
                        </div>
                        <button type="submit" class="btn btn-add w-100">Lưu Đối Tác</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <jsp:include page="footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>