<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.parking.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>个人信息 - 停车场管理系统(Personal Information - Parking Lot Management System )</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">停车场 - 个人中心(Parking lot - Personal Center)</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/user?action=dashboard">我的车辆(my car)</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/user?action=profile">个人信息（personal information ）</a></li>
                </ul>
                <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-outline-light btn-sm">退出(exit)</a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card">
                    <div class="card-header">修改个人信息(Modify personal information)</div>
                    <div class="card-body">
                      <% if(request.getAttribute("msg") != null) { %>
                            <div class="alert alert-success"><%= request.getAttribute("msg") %></div>
                        <% } %>
                        <% if(request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                        <% } %>
                        
                        <% User user = (User) session.getAttribute("user"); %>
                        
                        <form action="${pageContext.request.contextPath}/user?action=updateProfile" method="post">
                            <div class="mb-3">
                                <label class="form-label">用户名 (不可修改)(User name (unmodifiable))</label>
                                <input type="text" class="form-control" value="<%= user.getUsername() %>" disabled>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">用户类型(user type)</label>
                                <input type="text" class="form-control" value="<%= "MONTHLY".equals(user.getCardType()) ? "月卡用户(Monthly card user)" : "次卡用户(Secondary card user)" %>" disabled>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">手机号(cell-phone number )</label>
                                <input type="text" class="form-control" name="phone" value="<%= user.getPhone() %>" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">密码(password)</label>
                                <input type="text" class="form-control" name="password" value="<%= user.getPassword() %>" required>
                            </div>
                            <button type="submit" class="btn btn-primary">保存修改(Exit Discarding Changes)</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>