package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Inventory;

/**
 * DAO xử lý thao tác CRUD cho bảng Inventory (Tồn kho)
 */
public class InventoryDao extends DBContext {

    /**
     * Lấy toàn bộ dữ liệu tồn kho
     * @return danh sách tồn kho của tất cả sản phẩm
     */
    public List<Inventory> getAllInventory() {
        List<Inventory> list = new ArrayList<>();
        String sql = "SELECT * FROM Inventory";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                Inventory i = new Inventory();
                i.setProductID(rs.getInt("ProductID"));
                i.setQuantityInStock(rs.getInt("QuantityInStock"));
                i.setLastUpdated(rs.getDate("LastUpdated"));
                list.add(i);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm mới bản ghi tồn kho cho sản phẩm
     * @param i đối tượng Inventory cần thêm
     */
    public void insertInventory(Inventory i) {
        String sql = "INSERT INTO Inventory (ProductID, QuantityInStock, LastUpdated) VALUES (?, ?, ?)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, i.getProductID());
            pre.setInt(2, i.getQuantityInStock());
            pre.setDate(3, new java.sql.Date(i.getLastUpdated().getTime()));
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật số lượng tồn kho theo ProductID
     * @param i đối tượng Inventory chứa dữ liệu mới
     */
    public void updateInventory(Inventory i) {
        String sql = "UPDATE Inventory SET QuantityInStock = ?, LastUpdated = ? WHERE ProductID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, i.getQuantityInStock());
            pre.setDate(2, new java.sql.Date(i.getLastUpdated().getTime()));
            pre.setInt(3, i.getProductID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa bản ghi tồn kho theo ProductID
     * @param productID ID sản phẩm cần xóa tồn kho
     */
    public void deleteInventory(int productID) {
        String sql = "DELETE FROM Inventory WHERE ProductID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, productID);
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tìm thông tin tồn kho theo ProductID
     * @param productID ID sản phẩm cần tìm
     * @return đối tượng Inventory hoặc null nếu không tìm thấy
     */
    public Inventory getInventoryByProductId(int productID) {
        String sql = "SELECT * FROM Inventory WHERE ProductID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, productID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Inventory i = new Inventory();
                i.setProductID(rs.getInt("ProductID"));
                i.setQuantityInStock(rs.getInt("QuantityInStock"));
                i.setLastUpdated(rs.getDate("LastUpdated"));
                return i;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
