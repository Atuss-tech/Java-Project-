package model;

/**
 * Model đại diện cho bảng Users (Người dùng hệ thống)
 * Lưu trữ thông tin tài khoản: username, password, role, trạng thái
 */
public class Users {

    private int userID;         // ID người dùng (khóa chính, tự tăng)
    private String username;    // Tên đăng nhập
    private String password;    // Mật khẩu (plain text)
    private String fullName;    // Họ tên đầy đủ
    private String email;       // Email
    private String role;        // Vai trò: "ADMIN" hoặc "USER"
    private int isActive;       // Trạng thái: 1=Hoạt động, 0=Bị khóa
    private String createdAt;   // Ngày tạo tài khoản

    // Constructor mặc định
    public Users() {
    }

    // Constructor đầy đủ tham số
    public Users(int userID, String username, String password, String fullName,
                 String email, String role, int isActive, String createdAt) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    // === Getter & Setter ===

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getIsActive() {
        return isActive;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
