<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.parking.model.User" %>
<%@ page import="com.parking.model.Vehicle" %>
<!DOCTYPE html>
<html>
<head>
    <title>充值 - 停车场管理系统(Recharge - Parking Lot Management System)</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">停车场 - 个人中心(Parking lot - Personal Center)</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/user?action=dashboard">我的车辆（my car）</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/user?action=profile">个人信息（personal information ）</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">账户充值(account recharge)</div>
                    <div class="card-body">
                        <% 
                            User user = (User) session.getAttribute("user");
                            Vehicle v = (Vehicle) request.getAttribute("vehicle");
                            boolean isMonthly = "MONTHLY".equals(user.getCardType());
                        %>
                        <h5 class="card-title mb-4">充值对象(Recharge object)：<%= v.getLicensePlate() %></h5>
                        
                        <form action="${pageContext.request.contextPath}/user?action=recharge" method="post">
                            <input type="hidden" name="vehicleId" value="<%= v.getId() %>">
                            
                            <div class="mb-3">
                                <label class="form-label"><%= isMonthly ? "充值月数 (300元/月)(Recharge months (300 yuan per month))" : "充值次数 (10元/次)(Recharge times (10 yuan per time))" %></label>
                                <input type="number" class="form-control" name="value" min="1" required>
                            </div>
                            
                            <div class="alert alert-info">
                                <% if(isMonthly) { %>
                                    提示：月卡充值将延长该车辆的有效期。如果当前已过期，则从今天开始计算。(Note: Recharging the monthly card will extend the validity period of the vehicle. If the current period has expired, the calculation will start from today.)
                                <% } else { %>
                                    提示：次卡充值将增加该车辆的可用次数。(Note: Recharging a single card will increase the available times of the vehicle)
                                <% } %>
                            </div>
                            
                            <div class="d-flex justify-content-between">
                                <a href="${pageContext.request.contextPath}/user?action=dashboard" class="btn btn-secondary">返回(go back)</a>
                                <button type="submit" class="btn btn-success">确认支付(confirm payment)</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>