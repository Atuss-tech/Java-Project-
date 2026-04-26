package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Orders;

/**
 * DAO xử lý thao tác CRUD cho bảng Orders (Đơn hàng)
 */
public class OrdersDao extends DBContext {

    /**
     * Lấy toàn bộ đơn hàng
     * @return danh sách tất cả đơn hàng
     */
    public List<Orders> getAllOrders() {
        List<Orders> list = new ArrayList<>();
        String sql = "SELECT * FROM Orders";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                Orders o = new Orders();
                o.setOrderID(rs.getInt("OrderID"));
                o.setOrderCode(rs.getString("OrderCode"));
                o.setPartnerID(rs.getInt("PartnerID"));
                o.setOrderType(rs.getString("OrderType"));
                o.setOrderDate(rs.getDate("OrderDate"));
                o.setTotalAmount(rs.getDouble("TotalAmount"));
                o.setDiscount(rs.getDouble("Discount"));
                o.setPaidAmount(rs.getDouble("PaidAmount"));
                o.setNote(rs.getString("Note"));
                list.add(o);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm đơn hàng mới vào bảng Orders
     * @param o đối tượng đơn hàng cần thêm
     */
    public void insertOrder(Orders o) {
        String sql = "INSERT INTO Orders (OrderCode, PartnerID, OrderType, OrderDate, TotalAmount, Discount, PaidAmount, Note) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, o.getOrderCode());
            pre.setInt(2, o.getPartnerID());
            pre.setString(3, o.getOrderType());
            pre.setDate(4, new java.sql.Date(o.getOrderDate().getTime()));
            pre.setDouble(5, o.getTotalAmount());
            pre.setDouble(6, o.getDiscount());
            pre.setDouble(7, o.getPaidAmount());
            pre.setString(8, o.getNote());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật thông tin đơn hàng theo OrderID
     * @param o đối tượng đơn hàng chứa dữ liệu mới
     */
    public void updateOrder(Orders o) {
        String sql = "UPDATE Orders SET OrderCode = ?, PartnerID = ?, OrderType = ?, OrderDate = ?, TotalAmount = ?, Discount = ?, PaidAmount = ?, Note = ? WHERE OrderID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, o.getOrderCode());
            pre.setInt(2, o.getPartnerID());
            pre.setString(3, o.getOrderType());
            pre.setDate(4, new java.sql.Date(o.getOrderDate().getTime()));
            pre.setDouble(5, o.getTotalAmount());
            pre.setDouble(6, o.getDiscount());
            pre.setDouble(7, o.getPaidAmount());
            pre.setString(8, o.getNote());
            pre.setInt(9, o.getOrderID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa đơn hàng theo OrderID
     * @param orderID ID đơn hàng cần xóa
     */
    public void deleteOrder(int orderID) {
        String sql = "DELETE FROM Orders WHERE OrderID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, orderID);
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tìm đơn hàng theo OrderID
     * @param orderID ID đơn hàng cần tìm
     * @return đối tượng Orders hoặc null nếu không tìm thấy
     */
    public Orders getOrderById(int orderID) {
        String sql = "SELECT * FROM Orders WHERE OrderID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, orderID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Orders o = new Orders();
                o.setOrderID(rs.getInt("OrderID"));
                o.setOrderCode(rs.getString("OrderCode"));
                o.setPartnerID(rs.getInt("PartnerID"));
                o.setOrderType(rs.getString("OrderType"));
                o.setOrderDate(rs.getDate("OrderDate"));
                o.setTotalAmount(rs.getDouble("TotalAmount"));
                o.setDiscount(rs.getDouble("Discount"));
                o.setPaidAmount(rs.getDouble("PaidAmount"));
                o.setNote(rs.getString("Note"));
                return o;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
