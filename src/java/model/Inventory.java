package model;

import java.util.Date;

/**
 * Model đại diện cho bảng Inventory (Tồn kho)
 * Lưu trữ số lượng tồn kho theo từng sản phẩm
 */
public class Inventory {

    private int productID;        // ID sản phẩm (khóa chính, FK từ Products)
    private int quantityInStock;  // Số lượng tồn kho hiện tại
    private Date lastUpdated;     // Ngày cập nhật tồn kho gần nhất

    // Constructor mặc định
    public Inventory() {
    }

    // Constructor đầy đủ tham số
    public Inventory(int productID, int quantityInStock, Date lastUpdated) {
        this.productID = productID;
        this.quantityInStock = quantityInStock;
        this.lastUpdated = lastUpdated;
    }

    // === Getter & Setter ===

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(int quantityInStock) {
        this.quantityInStock = quantityInStock;
    }

    public Date getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Date lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
