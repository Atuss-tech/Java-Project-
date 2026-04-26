package model;

import java.util.Date;

/**
 * Model đại diện cho bảng Orders (Đơn hàng)
 * Lưu trữ thông tin đơn hàng nhập/xuất kho
 */
public class Orders {

    private int orderID;          // ID đơn hàng (khóa chính, tự tăng)
    private String orderCode;     // Mã đơn hàng (VD: DH001)
    private int partnerID;        // ID đối tác (FK từ Partners)
    private String orderType;     // Loại đơn: "Nhập" hoặc "Xuất"
    private Date orderDate;       // Ngày lập đơn hàng
    private double totalAmount;   // Tổng tiền trước chiết khấu (VNĐ)
    private double discount;      // Phần trăm chiết khấu (%)
    private double paidAmount;    // Số tiền đã thanh toán (VNĐ)
    private String note;          // Ghi chú đơn hàng

    // Constructor mặc định
    public Orders() {
    }

    // Constructor đầy đủ tham số
    public Orders(int orderID, String orderCode, int partnerID, String orderType, Date orderDate,
                  double totalAmount, double discount, double paidAmount, String note) {
        this.orderID = orderID;
        this.orderCode = orderCode;
        this.partnerID = partnerID;
        this.orderType = orderType;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.discount = discount;
        this.paidAmount = paidAmount;
        this.note = note;
    }

    // === Getter & Setter ===

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public int getPartnerID() {
        return partnerID;
    }

    public void setPartnerID(int partnerID) {
        this.partnerID = partnerID;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
