package controller;

import dal.PartnersDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import model.Partners;

/**
 * Controller xử lý các chức năng liên quan đến Đối tác (Partners)
 * URL: /Partners
 */
public class PartnersController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị danh sách đối tác
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // Lấy danh sách đối tác từ DB
        PartnersDao dao = new PartnersDao();
        List<Partners> partners = dao.getAllPartners();
        request.setAttribute("partners", partners);

        // Forward sang trang Partners.jsp
        request.getRequestDispatcher("View/Partners.jsp").forward(request, response);
    }

    /**
     * Xử lý POST: Thêm, sửa, xóa đối tác
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        PartnersDao dao = new PartnersDao();

        if ("add".equals(action)) {
            // Thêm đối tác mới
            try {
                String partnerCode = request.getParameter("partnerCode");
                String partnerName = request.getParameter("partnerName");
                String partnerType = request.getParameter("partnerType");
                String phone = request.getParameter("phone");
                String address = request.getParameter("address");

                // Xử lý currentDebt an toàn (loại bỏ dấu phân cách hàng nghìn)
                double currentDebt = 0;
                String debtStr = request.getParameter("currentDebt");
                if (debtStr != null && !debtStr.trim().isEmpty()) {
                    debtStr = debtStr.replace(".", "").replace(",", "");
                    currentDebt = Double.parseDouble(debtStr);
                }

                Partners p = new Partners();
                p.setPartnerCode(partnerCode);
                p.setPartnerName(partnerName);
                p.setPartnerType(partnerType);
                p.setPhone(phone != null ? phone : "");
                p.setAddress(address != null ? address : "");
                p.setCurrentDebt(currentDebt);

                dao.insertPartner(p);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if ("update".equals(action)) {
            // Cập nhật thông tin đối tác
            try {
                int partnerID = Integer.parseInt(request.getParameter("partnerID"));
                String partnerCode = request.getParameter("partnerCode");
                String partnerName = request.getParameter("partnerName");
                String partnerType = request.getParameter("partnerType");
                String phone = request.getParameter("phone");
                String address = request.getParameter("address");

                // Xử lý currentDebt an toàn
                double currentDebt = 0;
                String debtStr = request.getParameter("currentDebt");
                if (debtStr != null && !debtStr.trim().isEmpty()) {
                    debtStr = debtStr.replace(".", "").replace(",", "");
                    currentDebt = Double.parseDouble(debtStr);
                }

                Partners p = new Partners();
                p.setPartnerID(partnerID);
                p.setPartnerCode(partnerCode);
                p.setPartnerName(partnerName);
                p.setPartnerType(partnerType);
                p.setPhone(phone != null ? phone : "");
                p.setAddress(address != null ? address : "");
                p.setCurrentDebt(currentDebt);

                dao.updatePartner(p);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if ("delete".equals(action)) {
            // Xóa đối tác
            int partnerID = Integer.parseInt(request.getParameter("partnerID"));
            dao.deletePartner(partnerID);
        }

        // Redirect về trang danh sách đối tác
        response.sendRedirect(request.getContextPath() + "/Partners");
    }
}
