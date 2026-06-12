<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.parking.model.User" %>
<%@ page import="com.parking.model.Vehicle" %>
<!DOCTYPE html>
<html>
<head>
    <title>个人中心 - 停车场管理系统（Personal Center - Parking Lot Management System）</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">停车场 - 个人中心（Parking Lot - Personal Center）</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/user?action=dashboard">我的车辆（my car）</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/user?action=profile">个人信息（personal information ）</a></li>
                </ul>
                <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-outline-light btn-sm">退出（exit）</a>
            </div>
        </div>
    </nav>

    <div class="container">
        <% 
            User user = (User) session.getAttribute("user"); 
            String cardType = "MONTHLY".equals(user.getCardType()) ? "月卡用户(Monthly card user)" : "次卡用户(Secondary card user)";
        %>
        <div class="alert alert-light border shadow-sm">
            <h4>欢迎您(Welcome!)，<%= user.getUsername() %> <span class="badge bg-secondary fs-6"><%= cardType %></span></h4>
        </div>

        <div class="d-flex justify-content-between align-items-center mb-3">
            <h3>绑定车辆列表(Bind the vehicle list)</h3>
            <button class="btn btn-success" data-bs-toggle="modal" data-bs-target="#addVehicleModal">添加车牌(Add license plate)</button>
        </div>

        <div class="row">
            <%
                List<Vehicle> vehicles = (List<Vehicle>) request.getAttribute("vehicles");
                if (vehicles != null && !vehicles.isEmpty()) {
                    for (Vehicle v : vehicles) {
            %>
            <div class="col-md-4 mb-3">
                <div class="card h-100 shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title text-primary"><%= v.getLicensePlate() %></h5>
                        <p class="card-text mt-3">
                            <% if("MONTHLY".equals(user.getCardType())) { %>
                                <strong>到期日期(date due):</strong> <%= v.getExpiryDate() == null ? "未开通(have not opened)" : v.getExpiryDate() %>
                                <% 
                                    if(v.getExpiryDate() != null) {
                                        long now = new java.util.Date().getTime();
                                        long diff = v.getExpiryDate().getTime() - now;
                                        long days = diff / (1000 * 60 * 60 * 24);
                                        if(days < 0) {
                                %>
                                    <span class="text-danger">(已过期(out of date))</span>
                                <%      } else { %>
                                    <span class="text-success">(剩余 (out of date)<%= days %> 天(day))</span>
                                <%      }
                                    }
                                %>
                            <% } else { %>
                                <strong>剩余次数(residue degree):</strong> <span class="fs-4"><%= v.getRemainingTimes() %></span> 次(time)
                            <% } %>
                        </p>
                        <hr>
                        <div class="d-flex justify-content-between">
                            <div>
                                <a href="${pageContext.request.contextPath}/user?action=recharge&vehicleId=<%= v.getId() %>" class="btn btn-sm btn-outline-primary">充值(recharge)</a>
                                <form action="${pageContext.request.contextPath}/user?action=refund" method="post" style="display:inline;" onsubmit="return confirm('确定要退费吗？退费后余额/有效期将清零(Are you sure you want a refund? The balance/validity period will be reset to zero after the refund)。');">
                                    <input type="hidden" name="vehicleId" value="<%= v.getId() %>">
                                    <button type="submit" class="btn btn-sm btn-outline-warning">退费(return premium)</button>
                                </form>
                            </div>
                            <form action="${pageContext.request.contextPath}/user?action=deleteVehicle" method="post" onsubmit="return confirm('确定要移除该车辆吗？如果有余额请先退费(Are you sure you want to remove the vehicle? If there is a balance, please get a refund first)。');">
                                <input type="hidden" name="vehicleId" value="<%= v.getId() %>">
                                <button type="submit" class="btn btn-sm btn-danger">移除(remove)</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
            <%
                    }
                } else {
            %>
            <div class="col-12">
                <div class="alert alert-info">暂无绑定车辆，请点击右上角添加(There is no bound vehicle for now. Please click the "Add" button on the top right corner)。</div>
            </div>
            <% } %>
        </div>
    </div>

    <!-- Add Vehicle Modal -->
    <div class="modal fade" id="addVehicleModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">添加新车牌号（Add a new license plate number）</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="${pageContext.request.contextPath}/user?action=addVehicle" method="post">
                    <div class="modal-body">
                        <div class="mb-3">
                            <label class="form-label">车牌号码(license number)</label>
                            <input type="text" class="form-control" name="licensePlate" required placeholder="例如(such as)：京A88888">
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">取消(abolish)</button>
                        <button type="submit" class="btn btn-primary">确认添加(Add Comment Confirmation)</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/js/bootstrap.bundle.min.js"></script>
</body>
</html>