package controller;

import dal.CategoriesDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Categories;

/**
 * Controller xử lý các chức năng liên quan đến Danh mục (Categories)
 * URL: /Categories
 */
public class CategoriesController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị danh sách danh mục
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy danh sách danh mục từ DB
        CategoriesDao dao = new CategoriesDao();
        List<Categories> categories = dao.getAllCategories();
        request.setAttribute("categories", categories);

        // Forward sang trang Categories.jsp
        request.getRequestDispatcher("View/Categories.jsp").forward(request, response);
    }

    /**
     * Xử lý POST: Thêm, sửa, xóa danh mục
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        CategoriesDao dao = new CategoriesDao();

        if ("add".equals(action)) {
            // Thêm danh mục mới
            String categoryCode = request.getParameter("categoryCode");
            String categoryName = request.getParameter("categoryName");
            String description = request.getParameter("description");

            Categories c = new Categories();
            c.setCategoryCode(categoryCode);
            c.setCategoryName(categoryName);
            c.setDescription(description);

            dao.insertCategory(c);

        } else if ("update".equals(action)) {
            // Cập nhật danh mục
            int categoryID = Integer.parseInt(request.getParameter("categoryID"));
            String categoryCode = request.getParameter("categoryCode");
            String categoryName = request.getParameter("categoryName");
            String description = request.getParameter("description");

            Categories c = new Categories();
            c.setCategoryID(categoryID);
            c.setCategoryCode(categoryCode);
            c.setCategoryName(categoryName);
            c.setDescription(description);

            dao.updateCategory(c);

        } else if ("delete".equals(action)) {
            // Xóa danh mục
            int categoryID = Integer.parseInt(request.getParameter("categoryID"));
            dao.deleteCategory(categoryID);
        }

        // Redirect về trang danh sách danh mục
        response.sendRedirect(request.getContextPath() + "/Categories");
    }
}
