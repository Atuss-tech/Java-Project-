package model;

/**
 * Model đại diện cho bảng Categories (Danh mục sản phẩm)
 * Lưu trữ thông tin: mã danh mục, tên danh mục, mô tả
 */
public class Categories {

    private int categoryID;       // ID danh mục (khóa chính, tự tăng)
    private String categoryCode;  // Mã danh mục (VD: DM001)
    private String categoryName;  // Tên danh mục (VD: Nhôm Kiến Trúc)
    private String description;   // Mô tả danh mục

    // Constructor mặc định
    public Categories() {
    }

    // Constructor đầy đủ tham số
    public Categories(int categoryID, String categoryCode, String categoryName, String description) {
        this.categoryID = categoryID;
        this.categoryCode = categoryCode;
        this.categoryName = categoryName;
        this.description = description;
    }

    // === Getter & Setter ===

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
