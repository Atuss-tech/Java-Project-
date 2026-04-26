package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Lớp kết nối cơ sở dữ liệu SQL Server
 * Tất cả các DAO đều kế thừa từ lớp này để sử dụng connection chung
 */
public class DBContext {

    protected Connection connection; // Đối tượng kết nối DB, dùng chung cho các DAO con

    public DBContext() {
        try {
            // Thông tin kết nối SQL Server
            String user = "sa";
            String pass = "123456";
            String url = "jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=NhomKinh;encrypt=false;trustServerCertificate=true";

            // Nạp driver SQL Server và tạo kết nối
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
