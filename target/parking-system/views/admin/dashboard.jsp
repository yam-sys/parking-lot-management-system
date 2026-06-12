<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Map" %>
<!DOCTYPE html>
<html>
<head>
    <title>管理后台（back-end management） - 停车场管理系统（parking lot management system）</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="#">停车场后台（Parking lot back-end system）</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/admin?action=stats">数据统计（data statistics）</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin?action=users">用户管理（user management）</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin?action=income">收入清单（Income list）</a></li>
                </ul>
                <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-outline-light btn-sm">退出（exit）</a>
            </div>


        </div>
    </nav>

    <div class="container">
        <h2 class="mb-4">当月收入情况统计（Current monthly income statistics）</h2>
        
        <% Map<String, Double> stats = (Map<String, Double>) request.getAttribute("stats"); %>
<%--        从request请求域中获取后端传递的【统计数据】Map 集合；--%>
        
        <div class="row">
            <div class="col-md-3">
                <div class="card text-white bg-primary mb-3">
                    <div class="card-header">当月总收入（Total monthly income at present）</div>
                    <div class="card-body">
                        <h3 class="card-title">¥ <%= String.format("%.2f", stats.getOrDefault("total_income", 0.0)) %></h3>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card text-white bg-danger mb-3">
                    <div class="card-header">当月退费总额（Total amount of refunds for the current month）</div>
                    <div class="card-body">
                        <h3 class="card-title">¥ <%= String.format("%.2f", stats.getOrDefault("total_refund", 0.0)) %></h3>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card text-white bg-success mb-3">
                    <div class="card-header">月卡收入（Monthly card income）</div>
                    <div class="card-body">
                        <h3 class="card-title">¥ <%= String.format("%.2f", stats.getOrDefault("monthly_income", 0.0)) %></h3>
                    </div>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card text-white bg-info mb-3">
                    <div class="card-header">次卡收入（Sub-card income）</div>
                    <div class="card-body">
                        <h3 class="card-title">¥ <%= String.format("%.2f", stats.getOrDefault("times_income", 0.0)) %></h3>
                    </div>
                </div>
            </div>
        </div>
        
        <div class="alert alert-info mt-4">
            <i class="bi bi-info-circle"></i> 数据每日实时更新。
        </div>
    </div>
</body>
</html>