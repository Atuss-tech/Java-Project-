package controller;

import dal.OrdersDao;
import dal.PartnersDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import model.Orders;
import model.Partners;

/**
 * Controller xử lý các chức năng liên quan đến Đơn hàng (Orders)
 * URL: /Orders
 */
public class OrdersController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị danh sách đơn hàng
     * Đồng thời lấy danh sách Partners cho dropdown
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy danh sách đơn hàng từ DB
        OrdersDao ordersDao = new OrdersDao();
        List<Orders> orders = ordersDao.getAllOrders();
        request.setAttribute("orders", orders);

        // Lấy danh sách đối tác (cho dropdown chọn đối tác)
        PartnersDao partnersDao = new PartnersDao();
        List<Partners> partners = partnersDao.getAllPartners();
        request.setAttribute("partners", partners);

        // Forward sang trang Orders.jsp
        request.getRequestDispatcher("View/Orders.jsp").forward(request, response);
    }

    /**
     * Xử lý POST: Thêm, sửa, xóa đơn hàng
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        OrdersDao dao = new OrdersDao();

        if ("add".equals(action)) {
            // Thêm đơn hàng mới
            String orderCode = request.getParameter("orderCode");
            int partnerID = Integer.parseInt(request.getParameter("partnerID"));
            String orderType = request.getParameter("orderType"); // "Nhập" hoặc "Xuất"
            String orderDateStr = request.getParameter("orderDate");
            double totalAmount = Double.parseDouble(request.getParameter("totalAmount").replace(".", "").replace(",", ""));
            double discount = Double.parseDouble(request.getParameter("discount")); // Phần trăm chiết khấu
            double paidAmount = Double.parseDouble(request.getParameter("paidAmount").replace(".", "").replace(",", ""));
            String note = request.getParameter("note");

            Orders o = new Orders();
            o.setOrderCode(orderCode);
            o.setPartnerID(partnerID);
            o.setOrderType(orderType);
            // Chuyển đổi ngày từ chuỗi sang Date
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                o.setOrderDate(sdf.parse(orderDateStr));
            } catch (Exception e) {
                o.setOrderDate(new java.util.Date()); // Mặc định lấy ngày hiện tại
            }
            o.setTotalAmount(totalAmount);
            o.setDiscount(discount);
            o.setPaidAmount(paidAmount);
            o.setNote(note);

            dao.insertOrder(o);

        } else if ("update".equals(action)) {
            // Cập nhật đơn hàng
            int orderID = Integer.parseInt(request.getParameter("orderID"));
            String orderCode = request.getParameter("orderCode");
            int partnerID = Integer.parseInt(request.getParameter("partnerID"));
            String orderType = request.getParameter("orderType");
            String orderDateStr = request.getParameter("orderDate");
            double totalAmount = Double.parseDouble(request.getParameter("totalAmount").replace(".", "").replace(",", ""));
            double discount = Double.parseDouble(request.getParameter("discount"));
            double paidAmount = Double.parseDouble(request.getParameter("paidAmount").replace(".", "").replace(",", ""));
            String note = request.getParameter("note");

            Orders o = new Orders();
            o.setOrderID(orderID);
            o.setOrderCode(orderCode);
            o.setPartnerID(partnerID);
            o.setOrderType(orderType);
            // Chuyển đổi ngày từ chuỗi sang Date
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                o.setOrderDate(sdf.parse(orderDateStr));
            } catch (Exception e) {
                o.setOrderDate(new java.util.Date());
            }
            o.setTotalAmount(totalAmount);
            o.setDiscount(discount);
            o.setPaidAmount(paidAmount);
            o.setNote(note);

            dao.updateOrder(o);

        } else if ("delete".equals(action)) {
            // Xóa đơn hàng
            int orderID = Integer.parseInt(request.getParameter("orderID"));
            dao.deleteOrder(orderID);
        }

        // Redirect về trang danh sách đơn hàng
        response.sendRedirect(request.getContextPath() + "/Orders");
    }
}
