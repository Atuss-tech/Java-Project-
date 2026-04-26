package controller;

import dal.InventoryDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Inventory;

/**
 * Controller xử lý các chức năng liên quan đến Tồn kho (Inventory)
 * URL: /Inventory
 */
public class InventoryController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị danh sách tồn kho
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy danh sách tồn kho từ DB
        InventoryDao dao = new InventoryDao();
        List<Inventory> inventoryList = dao.getAllInventory();
        request.setAttribute("inventoryList", inventoryList);

        // Forward sang trang Inventory.jsp
        request.getRequestDispatcher("View/Inventory.jsp").forward(request, response);
    }

    /**
     * Xử lý POST: Thêm, sửa, xóa tồn kho
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        InventoryDao dao = new InventoryDao();

        if ("add".equals(action)) {
            // Thêm mới bản ghi tồn kho
            int productID = Integer.parseInt(request.getParameter("productID"));
            int quantity = Integer.parseInt(request.getParameter("quantityInStock"));

            Inventory i = new Inventory();
            i.setProductID(productID);
            i.setQuantityInStock(quantity);
            i.setLastUpdated(new java.util.Date());

            dao.insertInventory(i);

        } else if ("update".equals(action)) {
            // Cập nhật số lượng tồn kho
            int productID = Integer.parseInt(request.getParameter("productID"));
            int quantity = Integer.parseInt(request.getParameter("quantityInStock"));

            Inventory i = new Inventory();
            i.setProductID(productID);
            i.setQuantityInStock(quantity);
            i.setLastUpdated(new java.util.Date());

            dao.updateInventory(i);

        } else if ("delete".equals(action)) {
            // Xóa bản ghi tồn kho
            int productID = Integer.parseInt(request.getParameter("productID"));
            dao.deleteInventory(productID);
        }

        // Redirect về trang danh sách tồn kho
        response.sendRedirect(request.getContextPath() + "/Inventory");
    }
}
