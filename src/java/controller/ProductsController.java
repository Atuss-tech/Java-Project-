package controller;

import dal.CategoriesDao;
import dal.ProductsDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Categories;
import model.Products;

/**
 * Controller xử lý các chức năng liên quan đến Sản phẩm (Products)
 * URL: /Products
 */
public class ProductsController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị danh sách sản phẩm
     * Đồng thời lấy danh sách Categories cho dropdown
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy danh sách sản phẩm từ DB
        ProductsDao productsDao = new ProductsDao();
        List<Products> products = productsDao.getAllProducts();
        request.setAttribute("products", products);

        // Lấy danh sách danh mục (cho dropdown trong form thêm/sửa)
        CategoriesDao categoriesDao = new CategoriesDao();
        List<Categories> categories = categoriesDao.getAllCategories();
        request.setAttribute("categories", categories);

        // Forward sang trang Products.jsp
        request.getRequestDispatcher("View/Products.jsp").forward(request, response);
    }

    /**
     * Xử lý POST: Thêm, sửa, xóa sản phẩm
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        ProductsDao dao = new ProductsDao();

        if ("add".equals(action)) {
            // Thêm sản phẩm mới
            String productCode = request.getParameter("productCode");
            int categoryID = Integer.parseInt(request.getParameter("categoryID"));
            String productName = request.getParameter("productName");
            String color = request.getParameter("color");
            String thickness = request.getParameter("thickness");
            String unit = request.getParameter("unit");
            double weightPerUnit = Double.parseDouble(request.getParameter("weightPerUnit"));
            double retailPrice = Double.parseDouble(request.getParameter("retailPrice").replace(".", "").replace(",", ""));
            double wholesalePrice = Double.parseDouble(request.getParameter("wholesalePrice").replace(".", "").replace(",", ""));

            Products p = new Products();
            p.setProductCode(productCode);
            p.setCategoryID(categoryID);
            p.setProductName(productName);
            p.setColor(color);
            p.setThickness(thickness);
            p.setUnit(unit);
            p.setWeightPerUnit(weightPerUnit);
            p.setRetailPrice(retailPrice);
            p.setWholesalePrice(wholesalePrice);

            dao.insertProduct(p);

        } else if ("update".equals(action)) {
            // Cập nhật sản phẩm
            int productID = Integer.parseInt(request.getParameter("productID"));
            String productCode = request.getParameter("productCode");
            int categoryID = Integer.parseInt(request.getParameter("categoryID"));
            String productName = request.getParameter("productName");
            String color = request.getParameter("color");
            String thickness = request.getParameter("thickness");
            String unit = request.getParameter("unit");
            double weightPerUnit = Double.parseDouble(request.getParameter("weightPerUnit"));
            double retailPrice = Double.parseDouble(request.getParameter("retailPrice").replace(".", "").replace(",", ""));
            double wholesalePrice = Double.parseDouble(request.getParameter("wholesalePrice").replace(".", "").replace(",", ""));

            Products p = new Products();
            p.setProductID(productID);
            p.setProductCode(productCode);
            p.setCategoryID(categoryID);
            p.setProductName(productName);
            p.setColor(color);
            p.setThickness(thickness);
            p.setUnit(unit);
            p.setWeightPerUnit(weightPerUnit);
            p.setRetailPrice(retailPrice);
            p.setWholesalePrice(wholesalePrice);

            dao.updateProduct(p);

        } else if ("delete".equals(action)) {
            // Xóa sản phẩm
            int productID = Integer.parseInt(request.getParameter("productID"));
            dao.deleteProduct(productID);
        }

        // Redirect về trang danh sách sản phẩm
        response.sendRedirect(request.getContextPath() + "/Products");
    }
}
