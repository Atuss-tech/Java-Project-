package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Products;

/**
 * DAO xử lý thao tác CRUD cho bảng Products (Sản phẩm nhôm)
 */
public class ProductsDao extends DBContext {

    /**
     * Lấy toàn bộ sản phẩm từ bảng Products
     * @return danh sách tất cả sản phẩm
     */
    public List<Products> getAllProducts() {
        List<Products> list = new ArrayList<>();
        String sql = "SELECT * FROM Products";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                Products p = new Products();
                p.setProductID(rs.getInt("ProductID"));
                p.setProductCode(rs.getString("ProductCode"));
                p.setCategoryID(rs.getInt("CategoryID"));
                p.setProductName(rs.getString("ProductName"));
                p.setColor(rs.getString("Color"));
                p.setThickness(rs.getString("Thickness"));
                p.setUnit(rs.getString("Unit"));
                p.setWeightPerUnit(rs.getDouble("WeightPerUnit"));
                p.setRetailPrice(rs.getDouble("RetailPrice"));
                p.setWholesalePrice(rs.getDouble("WholesalePrice"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm sản phẩm mới vào bảng Products
     * @param p đối tượng sản phẩm cần thêm
     */
    public void insertProduct(Products p) {
        String sql = "INSERT INTO Products (ProductCode, CategoryID, ProductName, Color, Thickness, Unit, WeightPerUnit, RetailPrice, WholesalePrice) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, p.getProductCode());
            pre.setInt(2, p.getCategoryID());
            pre.setString(3, p.getProductName());
            pre.setString(4, p.getColor());
            pre.setString(5, p.getThickness());
            pre.setString(6, p.getUnit());
            pre.setDouble(7, p.getWeightPerUnit());
            pre.setDouble(8, p.getRetailPrice());
            pre.setDouble(9, p.getWholesalePrice());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật thông tin sản phẩm theo ProductID
     * @param p đối tượng sản phẩm chứa dữ liệu mới
     */
    public void updateProduct(Products p) {
        String sql = "UPDATE Products SET ProductCode = ?, CategoryID = ?, ProductName = ?, Color = ?, Thickness = ?, Unit = ?, WeightPerUnit = ?, RetailPrice = ?, WholesalePrice = ? WHERE ProductID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, p.getProductCode());
            pre.setInt(2, p.getCategoryID());
            pre.setString(3, p.getProductName());
            pre.setString(4, p.getColor());
            pre.setString(5, p.getThickness());
            pre.setString(6, p.getUnit());
            pre.setDouble(7, p.getWeightPerUnit());
            pre.setDouble(8, p.getRetailPrice());
            pre.setDouble(9, p.getWholesalePrice());
            pre.setInt(10, p.getProductID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa sản phẩm theo ProductID
     * @param productID ID sản phẩm cần xóa
     */
    public void deleteProduct(int productID) {
        String sql = "DELETE FROM Products WHERE ProductID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, productID);
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tìm sản phẩm theo ProductID
     * @param productID ID sản phẩm cần tìm
     * @return đối tượng Products hoặc null nếu không tìm thấy
     */
    public Products getProductById(int productID) {
        String sql = "SELECT * FROM Products WHERE ProductID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, productID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Products p = new Products();
                p.setProductID(rs.getInt("ProductID"));
                p.setProductCode(rs.getString("ProductCode"));
                p.setCategoryID(rs.getInt("CategoryID"));
                p.setProductName(rs.getString("ProductName"));
                p.setColor(rs.getString("Color"));
                p.setThickness(rs.getString("Thickness"));
                p.setUnit(rs.getString("Unit"));
                p.setWeightPerUnit(rs.getDouble("WeightPerUnit"));
                p.setRetailPrice(rs.getDouble("RetailPrice"));
                p.setWholesalePrice(rs.getDouble("WholesalePrice"));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
