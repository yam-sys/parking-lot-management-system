<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.parking.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>用户管理（user management） - 停车场管理系统（parking lot management system）</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">停车场后台（Parking lot back-end）</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin?action=stats">数据统计（data statistics）</a></li>
                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/admin?action=users">用户管理（user management）</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin?action=income">收入清单（Income list）</a></li>
                </ul>
                <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-outline-light btn-sm">退出（exit）</a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>注册用户列表（List of registered users）</h2>
            <form class="d-flex" action="${pageContext.request.contextPath}/admin" method="get">
                <input type="hidden" name="action" value="users">
                <input class="form-control me-2" type="search" name="keyword" placeholder="搜索用户名/手机/车牌（Search by username, mobile number or license plate number.）" aria-label="Search">
                <button class="btn btn-outline-primary" type="submit">搜索（search）</button>
            </form>
        </div>

        <table class="table table-striped table-hover">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>用户名（username）</th>
                    <th>手机号（ mobile number ）</th>
                    <th>注册类型（Registration type）</th>
                    <th>注册时间（Registration time）</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<User> users = (List<User>) request.getAttribute("users");
                    if (users != null && !users.isEmpty()) {
                        for (User u : users) {
                %>
                <tr>
                    <td><%= u.getId() %></td>
                    <td><%= u.getUsername() %></td>
                    <td><%= u.getPhone() %></td>
                    <td>
                        <% if("MONTHLY".equals(u.getCardType())) { %>
                            <span class="badge bg-success">月卡用户（Monthly card user）</span>
                        <% } else { %>
                            <span class="badge bg-info">次卡用户（secondary card user）</span>
                        <% } %>
                    </td>
                    <td><%= u.getRegisterDate() %></td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr><td colspan="5" class="text-center">暂无数据（no data）</td></tr>
                <% } %>
            </tbody>
        </table>
        
        <nav>
            <ul class="pagination justify-content-center">
                <%
                    Integer currentPage = (Integer) request.getAttribute("currentPage");
                    Integer totalPages = (Integer) request.getAttribute("totalPages");
                    if (currentPage != null && totalPages != null) {
                        for (int i = 1; i <= totalPages; i++) {
                %>
                    <li class="page-item <%= (i == currentPage) ? "active" : "" %>">
                        <a class="page-link" href="${pageContext.request.contextPath}/admin?action=users&page=<%= i %>"><%= i %></a>
                    </li>
                <%
                        }
                    }
                %>
            </ul>
        </nav>
    </div>
</body>
</html>