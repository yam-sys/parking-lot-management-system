package com.parking.servlet;

import com.parking.dao.AdminDAO;
import com.parking.dao.UserDAO;
import com.parking.model.Admin;
import com.parking.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private AdminDAO adminDAO = new AdminDAO();
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
            return;
        }
        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String type = req.getParameter("type"); // 'admin' or 'user'
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if ("admin".equals(type)) {
            Admin admin = adminDAO.login(username, password);
            if (admin != null) {
                HttpSession session = req.getSession();
                session.setAttribute("admin", admin);
                session.setAttribute("role", "admin");
                resp.sendRedirect(req.getContextPath() + "/admin?action=stats");
            } else {
                req.setAttribute("error", "管理员用户名或密码错误");
                req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
            }
        } else {
            User user = userDAO.login(username, password);
            if (user != null) {
                HttpSession session = req.getSession();
                session.setAttribute("user", user);
                session.setAttribute("role", "user");
                resp.sendRedirect(req.getContextPath() + "/user?action=dashboard");
            } else {
                req.setAttribute("error", "用户名或密码错误");
                req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
            }
        }
    }
}