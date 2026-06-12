package com.parking.servlet;

import com.parking.dao.IncomeDAO;
import com.parking.dao.UserDAO;
import com.parking.model.IncomeRecord;
import com.parking.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private IncomeDAO incomeDAO = new IncomeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if ("users".equals(action)) {
            String keyword = req.getParameter("keyword");
            int page = 1;
            try { page = Integer.parseInt(req.getParameter("page")); } catch (Exception e) {}
            int limit = 10;
            int offset = (page - 1) * limit;
            
            List<User> users = userDAO.searchUsers(keyword, offset, limit);
            int total = userDAO.countUsers(keyword);
            int totalPages = (int) Math.ceil((double) total / limit);
            
            req.setAttribute("users", users);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.getRequestDispatcher("/views/admin/user_list.jsp").forward(req, resp);
        } else if ("income".equals(action)) {
            String startDate = req.getParameter("startDate");
            String endDate = req.getParameter("endDate");
            int page = 1;
            try { page = Integer.parseInt(req.getParameter("page")); } catch (Exception e) {}
            int limit = 10;
            int offset = (page - 1) * limit;
            
            List<IncomeRecord> records = incomeDAO.searchRecords(startDate, endDate, offset, limit);
            int total = incomeDAO.countRecords(startDate, endDate);
            int totalPages = (int) Math.ceil((double) total / limit);
            
            req.setAttribute("records", records);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.getRequestDispatcher("/views/admin/income_list.jsp").forward(req, resp);
        } else {
            // stats
            Map<String, Double> stats = incomeDAO.getMonthlyStats();
            req.setAttribute("stats", stats);
            req.getRequestDispatcher("/views/admin/dashboard.jsp").forward(req, resp);
        }
    }
}