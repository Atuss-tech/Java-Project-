package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Users;

/**
 * DAO xử lý thao tác CRUD cho bảng Users (Người dùng)
 * Bao gồm: đăng nhập, đăng ký, kiểm tra tồn tại username
 */
public class UsersDao extends DBContext {

    /**
     * Đăng nhập: kiểm tra username, password và trạng thái active
     * Chỉ cho phép đăng nhập khi IsActive = 1
     * @param username tên đăng nhập
     * @param password mật khẩu
     * @return đối tượng Users nếu đăng nhập thành công, null nếu thất bại
     */
    public Users login(String username, String password) {
        String sql = "SELECT * FROM Users WHERE Username = ? AND Password = ? AND IsActive = 1";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, username);
            pre.setString(2, password);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Users u = new Users();
                u.setUserID(rs.getInt("UserID"));
                u.setUsername(rs.getString("Username"));
                u.setPassword(rs.getString("Password"));
                u.setFullName(rs.getString("FullName"));
                u.setEmail(rs.getString("Email"));
                u.setRole(rs.getString("Role"));
                u.setIsActive(rs.getInt("IsActive"));
                u.setCreatedAt(rs.getString("CreatedAt"));
                return u;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Đăng ký: thêm user mới vào bảng Users
     * Mặc định IsActive = 1 (tài khoản hoạt động)
     * @param u đối tượng user cần đăng ký
     * @return true nếu đăng ký thành công, false nếu thất bại
     */
    public boolean register(Users u) {
        String sql = "INSERT INTO Users (Username, Password, FullName, Email, Role, IsActive) VALUES (?, ?, ?, ?, ?, 1)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, u.getUsername());
            pre.setString(2, u.getPassword());
            pre.setString(3, u.getFullName());
            pre.setString(4, u.getEmail());
            pre.setString(5, u.getRole());
            pre.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Kiểm tra username đã tồn tại trong bảng Users chưa
     * @param username tên đăng nhập cần kiểm tra
     * @return true nếu đã tồn tại, false nếu chưa
     */
    public boolean checkUsernameExist(String username) {
        String sql = "SELECT * FROM Users WHERE Username = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, username);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Tìm user theo UserID
     * @param userID ID người dùng cần tìm
     * @return đối tượng Users hoặc null nếu không tìm thấy
     */
    public Users getUserById(int userID) {
        String sql = "SELECT * FROM Users WHERE UserID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, userID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Users u = new Users();
                u.setUserID(rs.getInt("UserID"));
                u.setUsername(rs.getString("Username"));
                u.setPassword(rs.getString("Password"));
                u.setFullName(rs.getString("FullName"));
                u.setEmail(rs.getString("Email"));
                u.setRole(rs.getString("Role"));
                u.setIsActive(rs.getInt("IsActive"));
                u.setCreatedAt(rs.getString("CreatedAt"));
                return u;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
