package com.parking.servlet;

import com.parking.dao.UserDAO;
import com.parking.dao.VehicleDAO;
import com.parking.model.User;
import com.parking.model.Vehicle;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    private VehicleDAO vehicleDAO = new VehicleDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String phone = req.getParameter("phone");
        String cardType = req.getParameter("cardType");
        String licensePlate = req.getParameter("licensePlate");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setPhone(phone);
        user.setCardType(cardType);

        int userId = userDAO.register(user);
        if (userId > 0) {
            // 注册成功，添加初始车辆
            Vehicle vehicle = new Vehicle();
            vehicle.setUserId(userId);
            vehicle.setLicensePlate(licensePlate);
            // 初始无余额/不过期
            vehicleDAO.addVehicle(vehicle);
            
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp?msg=registered");
        } else {
            req.setAttribute("error", "注册失败，用户名可能已存在");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
        }
    }
}