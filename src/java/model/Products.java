package model;

/**
 * Model đại diện cho bảng Products (Sản phẩm nhôm)
 * Lưu trữ thông tin chi tiết sản phẩm: mã, tên, màu sắc, độ dày, giá...
 */
public class Products {

    private int productID;          // ID sản phẩm (khóa chính, tự tăng)
    private String productCode;     // Mã sản phẩm (VD: AL-6063-001)
    private int categoryID;         // ID danh mục (FK từ Categories)
    private String productName;     // Tên sản phẩm
    private String color;           // Màu sắc (VD: Bạc Anod, Sơn đen)
    private String thickness;       // Độ dày (VD: 2.0mm)
    private String unit;            // Đơn vị tính (VD: mét, cây, kg)
    private double weightPerUnit;   // Trọng lượng mỗi đơn vị (kg)
    private double retailPrice;     // Giá bán lẻ (VNĐ)
    private double wholesalePrice;  // Giá bán sỉ (VNĐ)

    // Constructor mặc định
    public Products() {
    }

    // Constructor đầy đủ tham số
    public Products(int productID, String productCode, int categoryID, String productName,
                    String color, String thickness, String unit, double weightPerUnit,
                    double retailPrice, double wholesalePrice) {
        this.productID = productID;
        this.productCode = productCode;
        this.categoryID = categoryID;
        this.productName = productName;
        this.color = color;
        this.thickness = thickness;
        this.unit = unit;
        this.weightPerUnit = weightPerUnit;
        this.retailPrice = retailPrice;
        this.wholesalePrice = wholesalePrice;
    }

    // === Getter & Setter ===

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getThickness() {
        return thickness;
    }

    public void setThickness(String thickness) {
        this.thickness = thickness;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getWeightPerUnit() {
        return weightPerUnit;
    }

    public void setWeightPerUnit(double weightPerUnit) {
        this.weightPerUnit = weightPerUnit;
    }

    public double getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(double retailPrice) {
        this.retailPrice = retailPrice;
    }

    public double getWholesalePrice() {
        return wholesalePrice;
    }

    public void setWholesalePrice(double wholesalePrice) {
        this.wholesalePrice = wholesalePrice;
    }
}
