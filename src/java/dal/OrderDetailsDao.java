package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.OrderDetails;

/**
 * DAO xử lý thao tác CRUD cho bảng OrderDetails (Chi tiết đơn hàng)
 */
public class OrderDetailsDao extends DBContext {

    /**
     * Lấy toàn bộ chi tiết đơn hàng
     * @return danh sách tất cả chi tiết đơn hàng
     */
    public List<OrderDetails> getAllOrderDetails() {
        List<OrderDetails> list = new ArrayList<>();
        String sql = "SELECT * FROM OrderDetails";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                OrderDetails od = new OrderDetails();
                od.setOrderDetailID(rs.getInt("OrderDetailID"));
                od.setOrderID(rs.getInt("OrderID"));
                od.setProductID(rs.getInt("ProductID"));
                od.setQuantity(rs.getInt("Quantity"));
                od.setUnitPrice(rs.getDouble("UnitPrice"));
                od.setSubTotal(rs.getDouble("SubTotal"));
                list.add(od);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm chi tiết đơn hàng mới (một dòng sản phẩm trong đơn)
     * @param od đối tượng OrderDetails cần thêm
     */
    public void insertOrderDetail(OrderDetails od) {
        String sql = "INSERT INTO OrderDetails (OrderID, ProductID, Quantity, UnitPrice, SubTotal) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, od.getOrderID());
            pre.setInt(2, od.getProductID());
            pre.setInt(3, od.getQuantity());
            pre.setDouble(4, od.getUnitPrice());
            pre.setDouble(5, od.getSubTotal());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật chi tiết đơn hàng theo OrderDetailID
     * @param od đối tượng OrderDetails chứa dữ liệu mới
     */
    public void updateOrderDetail(OrderDetails od) {
        String sql = "UPDATE OrderDetails SET OrderID = ?, ProductID = ?, Quantity = ?, UnitPrice = ?, SubTotal = ? WHERE OrderDetailID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, od.getOrderID());
            pre.setInt(2, od.getProductID());
            pre.setInt(3, od.getQuantity());
            pre.setDouble(4, od.getUnitPrice());
            pre.setDouble(5, od.getSubTotal());
            pre.setInt(6, od.getOrderDetailID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa chi tiết đơn hàng theo OrderDetailID
     * @param orderDetailID ID chi tiết đơn hàng cần xóa
     */
    public void deleteOrderDetail(int orderDetailID) {
        String sql = "DELETE FROM OrderDetails WHERE OrderDetailID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, orderDetailID);
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tìm chi tiết đơn hàng theo OrderDetailID
     * @param orderDetailID ID chi tiết cần tìm
     * @return đối tượng OrderDetails hoặc null nếu không tìm thấy
     */
    public OrderDetails getOrderDetailById(int orderDetailID) {
        String sql = "SELECT * FROM OrderDetails WHERE OrderDetailID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, orderDetailID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                OrderDetails od = new OrderDetails();
                od.setOrderDetailID(rs.getInt("OrderDetailID"));
                od.setOrderID(rs.getInt("OrderID"));
                od.setProductID(rs.getInt("ProductID"));
                od.setQuantity(rs.getInt("Quantity"));
                od.setUnitPrice(rs.getDouble("UnitPrice"));
                od.setSubTotal(rs.getDouble("SubTotal"));
                return od;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
