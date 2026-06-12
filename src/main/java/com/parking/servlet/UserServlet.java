package com.parking.servlet;

import com.parking.dao.IncomeDAO;
import com.parking.dao.UserDAO;
import com.parking.dao.VehicleDAO;
import com.parking.model.IncomeRecord;
import com.parking.model.User;
import com.parking.model.Vehicle;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.Calendar;
import java.util.List;

@WebServlet("/user")
public class UserServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private IncomeDAO incomeDAO = new IncomeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if ("dashboard".equals(action)) {
            List<Vehicle> vehicles = vehicleDAO.getVehiclesByUserId(user.getId());
            req.setAttribute("vehicles", vehicles);
            req.getRequestDispatcher("/views/user/dashboard.jsp").forward(req, resp);
        } else if ("profile".equals(action)) {
            req.getRequestDispatcher("/views/user/profile.jsp").forward(req, resp);
        } else if ("recharge".equals(action)) {
            int vehicleId = Integer.parseInt(req.getParameter("vehicleId"));
            Vehicle vehicle = vehicleDAO.getVehicleById(vehicleId);
            req.setAttribute("vehicle", vehicle);
            req.getRequestDispatcher("/views/user/recharge.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if ("updateProfile".equals(action)) {
            String password = req.getParameter("password");
            String phone = req.getParameter("phone");
            user.setPassword(password);
            user.setPhone(phone);
            if (userDAO.updateUser(user)) {
                session.setAttribute("user", user); // update session
                req.setAttribute("msg", "信息更新成功");
            } else {
                req.setAttribute("error", "更新失败");
            }
            req.getRequestDispatcher("/views/user/profile.jsp").forward(req, resp);
        } else if ("addVehicle".equals(action)) {
            String licensePlate = req.getParameter("licensePlate");
            Vehicle v = new Vehicle();
            v.setUserId(user.getId());
            v.setLicensePlate(licensePlate);
            vehicleDAO.addVehicle(v);
            resp.sendRedirect(req.getContextPath() + "/user?action=dashboard");
        } else if ("deleteVehicle".equals(action)) {
            int vehicleId = Integer.parseInt(req.getParameter("vehicleId"));
            Vehicle v = vehicleDAO.getVehicleById(vehicleId);
            if (v != null) {
                // 检查是否有余额或有效期
                boolean canDelete = false;
                if ("TIMES".equals(user.getCardType())) {
                    if (v.getRemainingTimes() <= 0) canDelete = true;
                } else {
                    if (v.getExpiryDate() == null || v.getExpiryDate().before(new java.util.Date())) canDelete = true;
                }
                
                if (canDelete) {
                    vehicleDAO.deleteVehicle(vehicleId);
                } else {
                    // 这里简化处理，直接不让删，实际应提示用户
                }
            }
            resp.sendRedirect(req.getContextPath() + "/user?action=dashboard");
        } else if ("recharge".equals(action)) {
            int vehicleId = Integer.parseInt(req.getParameter("vehicleId"));
            int value = Integer.parseInt(req.getParameter("value")); // 次数或月数
            
            Vehicle v = vehicleDAO.getVehicleById(vehicleId);
            BigDecimal amount = BigDecimal.ZERO;
            
            if ("TIMES".equals(user.getCardType())) {
                amount = new BigDecimal(value * 10); // 10元/次
                v.setRemainingTimes(v.getRemainingTimes() + value);
            } else {
                amount = new BigDecimal(value * 300); // 300元/月
                Calendar cal = Calendar.getInstance();
                if (v.getExpiryDate() != null && v.getExpiryDate().after(new java.util.Date())) {
                    cal.setTime(v.getExpiryDate());
                }
                cal.add(Calendar.MONTH, value);
                v.setExpiryDate(new Date(cal.getTimeInMillis()));
            }
            
            vehicleDAO.updateVehicle(v);
            
            // 记录收入
            IncomeRecord ir = new IncomeRecord();
            ir.setUserId(user.getId());
            ir.setLicensePlate(v.getLicensePlate());
            ir.setAmount(amount);
            ir.setType("RECHARGE");
            ir.setCategory(user.getCardType());
            incomeDAO.addRecord(ir);
            
            resp.sendRedirect(req.getContextPath() + "/user?action=dashboard");
        } else if ("refund".equals(action)) {
            int vehicleId = Integer.parseInt(req.getParameter("vehicleId"));
            Vehicle v = vehicleDAO.getVehicleById(vehicleId);
            BigDecimal refundAmount = BigDecimal.ZERO;
            
            if ("TIMES".equals(user.getCardType())) {
                refundAmount = new BigDecimal(v.getRemainingTimes() * 10);
                v.setRemainingTimes(0);
            } else {
                if (v.getExpiryDate() != null && v.getExpiryDate().after(new java.util.Date())) {
                    long diff = v.getExpiryDate().getTime() - System.currentTimeMillis();
                    long days = diff / (1000 * 60 * 60 * 24);
                    refundAmount = new BigDecimal(days * 10); // 10元/天
                    
                    // 设置过期时间为昨天
                    Calendar cal = Calendar.getInstance();
                    cal.add(Calendar.DAY_OF_YEAR, -1);
                    v.setExpiryDate(new Date(cal.getTimeInMillis()));
                }
            }
            
            if (refundAmount.compareTo(BigDecimal.ZERO) > 0) {
                vehicleDAO.updateVehicle(v);
                
                IncomeRecord ir = new IncomeRecord();
                ir.setUserId(user.getId());
                ir.setLicensePlate(v.getLicensePlate());
                ir.setAmount(refundAmount);
                ir.setType("REFUND");
                ir.setCategory(user.getCardType());
                incomeDAO.addRecord(ir);
            }
            
            resp.sendRedirect(req.getContextPath() + "/user?action=dashboard");
        }
    }
}