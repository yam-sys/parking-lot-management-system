<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.parking.model.IncomeRecord" %>
<!DOCTYPE html>
<html>
<head>
    <title>收入清单（Income List） - 停车场管理系统（parking lot management system）</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">停车场后台（Back of the parking lot）</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin?action=stats">数据统计（data statistics）</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin?action=users">用户管理（user management）</a></li>
                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/admin?action=income">收入清单（Income list）</a></li>
                </ul>
                <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-outline-light btn-sm">退出（exit）</a>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>停车场收入清单（Parking Lot Revenue List）</h2>
            <form class="d-flex" action="${pageContext.request.contextPath}/admin" method="get">
                <input type="hidden" name="action" value="income">
<%--                查询收入记录--%>
                <input class="form-control me-2" type="date" name="startDate">
                <input class="form-control me-2" type="date" name="endDate">
                <button class="btn btn-outline-primary" type="submit">筛选（filtrate）</button>
            </form>
        </div>

        <table class="table table-striped table-hover">
            <thead>
                <tr>
                    <th>交易ID（Transaction ID）</th>
                    <th>车牌号（license plate number）</th>
                    <th>金额（money）</th>
                    <th>类型（type）</th>
                    <th>分类（classification）</th>
                    <th>交易时间（trading hour）</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<IncomeRecord> records = (List<IncomeRecord>) request.getAttribute("records");
                    if (records != null && !records.isEmpty()) {
                        for (IncomeRecord r : records) {
                %>
                <tr>
                    <td><%= r.getId() %></td>
                    <td><%= r.getLicensePlate() %></td>
                    <td class="<%= "REFUND".equals(r.getType()) ? "text-danger" : "text-success" %>">
                        <%= "REFUND".equals(r.getType()) ? "-" : "+" %> ¥<%= r.getAmount() %>
                    </td>
                    <td>
                        <%= "RECHARGE".equals(r.getType()) ? "充值（recharge）" : "退费（return premium）" %>
                    </td>
                    <td>
                        <%= "MONTHLY".equals(r.getCategory()) ? "月卡（month card）" : "次卡（secondary card）" %>
                    </td>
                    <td><%= r.getTransactionDate() %></td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr><td colspan="6" class="text-center">暂无数据（no data）</td></tr>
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
                        <a class="page-link" href="${pageContext.request.contextPath}/admin?action=income&page=<%= i %>"><%= i %></a>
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