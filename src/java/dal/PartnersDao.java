package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Partners;

/**
 * DAO xử lý thao tác CRUD cho bảng Partners (Đối tác)
 */
public class PartnersDao extends DBContext {

    /**
     * Lấy toàn bộ danh sách đối tác
     * @return danh sách tất cả đối tác
     */
    public List<Partners> getAllPartners() {
        List<Partners> list = new ArrayList<>();
        String sql = "SELECT * FROM Partners";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs = pre.executeQuery();
            while (rs.next()) {
                Partners p = new Partners();
                p.setPartnerID(rs.getInt("PartnerID"));
                p.setPartnerCode(rs.getString("PartnerCode"));
                p.setPartnerName(rs.getString("PartnerName"));
                // PartnerType là int trong DB: 1=Khách hàng, 2=Nhà cung cấp, 3=Cả hai
                p.setPartnerType(String.valueOf(rs.getInt("PartnerType")));
                p.setPhone(rs.getString("Phone"));
                p.setAddress(rs.getString("Address"));
                p.setCurrentDebt(rs.getDouble("CurrentDebt"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Thêm đối tác mới vào bảng Partners
     * @param p đối tượng đối tác cần thêm
     */
    public void insertPartner(Partners p) {
        String sql = "INSERT INTO Partners (PartnerCode, PartnerName, PartnerType, Phone, Address, CurrentDebt) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, p.getPartnerCode());
            pre.setString(2, p.getPartnerName());
            pre.setInt(3, Integer.parseInt(p.getPartnerType()));
            pre.setString(4, p.getPhone());
            pre.setString(5, p.getAddress());
            pre.setDouble(6, p.getCurrentDebt());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Cập nhật thông tin đối tác theo PartnerID
     * @param p đối tượng đối tác chứa dữ liệu mới
     */
    public void updatePartner(Partners p) {
        String sql = "UPDATE Partners SET PartnerCode = ?, PartnerName = ?, PartnerType = ?, Phone = ?, Address = ?, CurrentDebt = ? WHERE PartnerID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setString(1, p.getPartnerCode());
            pre.setString(2, p.getPartnerName());
            pre.setInt(3, Integer.parseInt(p.getPartnerType()));
            pre.setString(4, p.getPhone());
            pre.setString(5, p.getAddress());
            pre.setDouble(6, p.getCurrentDebt());
            pre.setInt(7, p.getPartnerID());
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Xóa đối tác theo PartnerID
     * @param partnerID ID đối tác cần xóa
     */
    public void deletePartner(int partnerID) {
        String sql = "DELETE FROM Partners WHERE PartnerID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, partnerID);
            pre.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tìm đối tác theo PartnerID
     * @param partnerID ID đối tác cần tìm
     * @return đối tượng Partners hoặc null nếu không tìm thấy
     */
    public Partners getPartnerById(int partnerID) {
        String sql = "SELECT * FROM Partners WHERE PartnerID = ?";
        try {
            PreparedStatement pre = connection.prepareStatement(sql);
            pre.setInt(1, partnerID);
            ResultSet rs = pre.executeQuery();
            if (rs.next()) {
                Partners p = new Partners();
                p.setPartnerID(rs.getInt("PartnerID"));
                p.setPartnerCode(rs.getString("PartnerCode"));
                p.setPartnerName(rs.getString("PartnerName"));
                p.setPartnerType(String.valueOf(rs.getInt("PartnerType")));
                p.setPhone(rs.getString("Phone"));
                p.setAddress(rs.getString("Address"));
                p.setCurrentDebt(rs.getDouble("CurrentDebt"));
                return p;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
