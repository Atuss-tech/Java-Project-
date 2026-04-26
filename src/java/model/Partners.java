package model;

/**
 * Model đại diện cho bảng Partners (Đối tác)
 * Lưu trữ thông tin khách hàng và nhà cung cấp
 */
public class Partners {

    private int partnerID;        // ID đối tác (khóa chính, tự tăng)
    private String partnerCode;   // Mã đối tác (VD: DT001)
    private String partnerName;   // Tên đối tác
    private String partnerType;   // Loại: 1=Khách hàng, 2=Nhà cung cấp, 3=Cả hai
    private String phone;         // Số điện thoại
    private String address;       // Địa chỉ
    private double currentDebt;   // Công nợ hiện tại (VNĐ)

    // Constructor mặc định
    public Partners() {
    }

    // Constructor đầy đủ tham số
    public Partners(int partnerID, String partnerCode, String partnerName, String partnerType,
                    String phone, String address, double currentDebt) {
        this.partnerID = partnerID;
        this.partnerCode = partnerCode;
        this.partnerName = partnerName;
        this.partnerType = partnerType;
        this.phone = phone;
        this.address = address;
        this.currentDebt = currentDebt;
    }

    // === Getter & Setter ===

    public int getPartnerID() {
        return partnerID;
    }

    public void setPartnerID(int partnerID) {
        this.partnerID = partnerID;
    }

    public String getPartnerCode() {
        return partnerCode;
    }

    public void setPartnerCode(String partnerCode) {
        this.partnerCode = partnerCode;
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public String getPartnerType() {
        return partnerType;
    }

    public void setPartnerType(String partnerType) {
        this.partnerType = partnerType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getCurrentDebt() {
        return currentDebt;
    }

    public void setCurrentDebt(double currentDebt) {
        this.currentDebt = currentDebt;
    }
}
