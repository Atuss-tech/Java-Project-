package model;

/**
 * Model đại diện cho bảng OrderDetails (Chi tiết đơn hàng)
 * Mỗi record là một dòng sản phẩm trong đơn hàng
 */
public class OrderDetails {

    private int orderDetailID;  // ID chi tiết đơn hàng (khóa chính, tự tăng)
    private int orderID;        // ID đơn hàng (FK từ Orders)
    private int productID;      // ID sản phẩm (FK từ Products)
    private int quantity;       // Số lượng mua
    private double unitPrice;   // Đơn giá (VNĐ)
    private double subTotal;    // Thành tiền = quantity * unitPrice

    // Constructor mặc định
    public OrderDetails() {
    }

    // Constructor đầy đủ tham số
    public OrderDetails(int orderDetailID, int orderID, int productID, int quantity, double unitPrice, double subTotal) {
        this.orderDetailID = orderDetailID;
        this.orderID = orderID;
        this.productID = productID;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subTotal = subTotal;
    }

    // === Getter & Setter ===

    public int getOrderDetailID() {
        return orderDetailID;
    }

    public void setOrderDetailID(int orderDetailID) {
        this.orderDetailID = orderDetailID;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }
}
