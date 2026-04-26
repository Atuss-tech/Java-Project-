package controller;

import dal.OrderDetailsDao;
import dal.OrdersDao;
import dal.ProductsDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.OrderDetails;
import model.Orders;
import model.Products;

/**
 * Controller xử lý các chức năng liên quan đến Chi tiết đơn hàng (OrderDetails)
 * URL: /OrderDetails
 */
public class OrderDetailsController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị danh sách chi tiết đơn hàng
     * Đồng thời lấy danh sách Orders và Products cho dropdown
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy danh sách chi tiết đơn hàng
        OrderDetailsDao odDao = new OrderDetailsDao();
        List<OrderDetails> orderDetails = odDao.getAllOrderDetails();
        request.setAttribute("orderDetails", orderDetails);

        // Lấy danh sách đơn hàng (cho dropdown chọn đơn hàng)
        OrdersDao ordersDao = new OrdersDao();
        List<Orders> orders = ordersDao.getAllOrders();
        request.setAttribute("orders", orders);

        // Lấy danh sách sản phẩm (cho dropdown chọn sản phẩm)
        ProductsDao productsDao = new ProductsDao();
        List<Products> products = productsDao.getAllProducts();
        request.setAttribute("products", products);

        // Forward sang trang OrderDetails.jsp
        request.getRequestDispatcher("View/OrderDetails.jsp").forward(request, response);
    }

    /**
     * Xử lý POST: Thêm, sửa, xóa chi tiết đơn hàng
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        OrderDetailsDao dao = new OrderDetailsDao();

        if ("add".equals(action)) {
            // Thêm chi tiết đơn hàng mới
            try {
                int orderID = Integer.parseInt(request.getParameter("orderID"));
                int productID = Integer.parseInt(request.getParameter("productID"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                double unitPrice = Double.parseDouble(request.getParameter("unitPrice").replace(".", "").replace(",", ""));

                // Tự tính SubTotal = quantity * unitPrice
                double subTotal = quantity * unitPrice;

                OrderDetails od = new OrderDetails();
                od.setOrderID(orderID);
                od.setProductID(productID);
                od.setQuantity(quantity);
                od.setUnitPrice(unitPrice);
                od.setSubTotal(subTotal);

                dao.insertOrderDetail(od);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if ("update".equals(action)) {
            // Cập nhật chi tiết đơn hàng
            try {
                int orderDetailID = Integer.parseInt(request.getParameter("orderDetailID"));
                int orderID = Integer.parseInt(request.getParameter("orderID"));
                int productID = Integer.parseInt(request.getParameter("productID"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                double unitPrice = Double.parseDouble(request.getParameter("unitPrice").replace(".", "").replace(",", ""));

                // Tự tính SubTotal = quantity * unitPrice
                double subTotal = quantity * unitPrice;

                OrderDetails od = new OrderDetails();
                od.setOrderDetailID(orderDetailID);
                od.setOrderID(orderID);
                od.setProductID(productID);
                od.setQuantity(quantity);
                od.setUnitPrice(unitPrice);
                od.setSubTotal(subTotal);

                dao.updateOrderDetail(od);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if ("delete".equals(action)) {
            // Xóa chi tiết đơn hàng
            int orderDetailID = Integer.parseInt(request.getParameter("orderDetailID"));
            dao.deleteOrderDetail(orderDetailID);
        }

        // Redirect về trang danh sách chi tiết đơn hàng
        response.sendRedirect(request.getContextPath() + "/OrderDetails");
    }
}
