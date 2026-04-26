package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Categories;

/**
 * DAO xử lý thao tác CRUD cho bảng Categories (Danh mục sản phẩm)
 */
public class CategoriesDao extends DBContext {

    /**
     * Lấy toàn bộ danh mục từ bảng Categories
     * @return danh sách tất cả danh mục
     */
    public List<Categories> getAllCategories() {
        List<Categories> list = new ArrayList<>();
        String sql = "SELECT * FROM Categories";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                Categories c = new Categories();
                c.setCategoryID(rs.getInt("CategoryID"));
                c.setCategoryCode(rs.getString("CategoryCode"));
                c.setCategoryName(rs.getString("CategoryName"));
                c.setDescription(rs.getString("Description"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm danh mục mới vào bảng Categories
     * @param c đối tượng danh mục cần thêm
     */
    public void insertCategory(Categories c) {
        String sql = "INSERT INTO Categories (CategoryCode, CategoryName, Description) VALUES (?, ?, ?)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, c.getCategoryCode());
            pre.setString(2, c.getCategoryName());
            pre.setString(3, c.getDescription());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật thông tin danh mục theo CategoryID
     * @param c đối tượng danh mục chứa dữ liệu mới
     */
    public void updateCategory(Categories c) {
        String sql = "UPDATE Categories SET CategoryCode = ?, CategoryName = ?, Description = ? WHERE CategoryID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, c.getCategoryCode());
            pre.setString(2, c.getCategoryName());
            pre.setString(3, c.getDescription());
            pre.setInt(4, c.getCategoryID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa danh mục theo CategoryID
     * @param categoryID ID danh mục cần xóa
     */
    public void deleteCategory(int categoryID) {
        String sql = "DELETE FROM Categories WHERE CategoryID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, categoryID);
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tìm danh mục theo CategoryID
     * @param categoryID ID danh mục cần tìm
     * @return đối tượng Categories hoặc null nếu không tìm thấy
     */
    public Categories getCategoryById(int categoryID) {
        String sql = "SELECT * FROM Categories WHERE CategoryID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, categoryID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Categories c = new Categories();
                c.setCategoryID(rs.getInt("CategoryID"));
                c.setCategoryCode(rs.getString("CategoryCode"));
                c.setCategoryName(rs.getString("CategoryName"));
                c.setDescription(rs.getString("Description"));
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
