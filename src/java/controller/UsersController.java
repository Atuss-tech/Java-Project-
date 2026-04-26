package controller;

import dal.UsersDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.Users;

/**
 * Controller xử lý đăng nhập, đăng ký, đăng xuất
 * URL: /Users
 */
public class UsersController extends HttpServlet {

    /**
     * Xử lý GET: Hiển thị trang đăng nhập, đăng ký hoặc xử lý đăng xuất
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("login".equals(action)) {
            // Hiển thị trang đăng nhập
            request.getRequestDispatcher("View/Login.jsp").forward(request, response);

        } else if ("register".equals(action)) {
            // Hiển thị trang đăng ký
            request.getRequestDispatcher("View/Register.jsp").forward(request, response);

        } else if ("logout".equals(action)) {
            // Đăng xuất: hủy session và quay về trang chủ
            HttpSession session = request.getSession();
            session.invalidate();
            response.sendRedirect(request.getContextPath() + "/index.jsp");

        } else {
            // Mặc định chuyển về trang đăng nhập
            request.getRequestDispatcher("View/Login.jsp").forward(request, response);
        }
    }

    /**
     * Xử lý POST: Đăng nhập hoặc đăng ký tài khoản
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        UsersDao dao = new UsersDao();

        if ("login".equals(action)) {
            // === Xử lý đăng nhập ===
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            Users user = dao.login(username, password);

            if (user != null) {
                // Đăng nhập thành công: lưu user vào session
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                response.sendRedirect(request.getContextPath() + "/index.jsp");
            } else {
                // Đăng nhập thất bại: hiện thông báo lỗi
                request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("View/Login.jsp").forward(request, response);
            }

        } else if ("register".equals(action)) {
            // === Xử lý đăng ký ===
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String confirmPassword = request.getParameter("confirmPassword");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");

            // Kiểm tra mật khẩu xác nhận
            if (!password.equals(confirmPassword)) {
                request.setAttribute("error", "Mật khẩu xác nhận không khớp!");
                request.getRequestDispatcher("View/Register.jsp").forward(request, response);
                return;
            }

            // Kiểm tra username đã tồn tại chưa
            if (dao.checkUsernameExist(username)) {
                request.setAttribute("error", "Tên đăng nhập đã tồn tại!");
                request.getRequestDispatcher("View/Register.jsp").forward(request, response);
                return;
            }

            // Tạo user mới với role mặc định là USER
            Users newUser = new Users();
            newUser.setUsername(username);
            newUser.setPassword(password);
            newUser.setFullName(fullName);
            newUser.setEmail(email != null ? email : "");
            newUser.setRole("USER"); // Mặc định là User

            boolean success = dao.register(newUser);

            if (success) {
                // Đăng ký thành công: chuyển về trang đăng nhập
                request.setAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
                request.getRequestDispatcher("View/Login.jsp").forward(request, response);
            } else {
                // Đăng ký thất bại
                request.setAttribute("error", "Đăng ký thất bại! Vui lòng thử lại.");
                request.getRequestDispatcher("View/Register.jsp").forward(request, response);
            }
        }
    }
}
