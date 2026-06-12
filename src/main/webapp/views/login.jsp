<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录（login） - 停车场管理系统（parking lot management system）</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: url('${pageContext.request.contextPath}/views/images/微信图片_20260105190612.jpg') no-repeat center center fixed;') no-repeat center center fixed;
            background-size: cover;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .card {
            border: none;
            border-radius: 1rem;
            box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.15);
            background: rgba(255, 255, 255, 0.95);
        }
        .card-header {
            background-color: transparent;
            border-bottom: none;
            padding-bottom: 0;
            text-align: center;
            padding-top: 2rem;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-5 col-lg-4">
                <div class="card">
                    <div class="card-header">
                        <h3 class="mb-0">停车场管理系统（parking lot management system）</h3>
                        <p class="text-muted small mt-2">欢迎登录（Welcome to log in）</p>
                    </div>
                    <div class="card-body p-4">
                        <% if(request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger" role="alert">
                                <%= request.getAttribute("error") %>
                            </div>
                        <% } %>
                        <% if(request.getParameter("msg") != null && request.getParameter("msg").equals("registered")) { %>
                            <div class="alert alert-success" role="alert">
                                注册成功，请登录（Registration successful. Please log in.）
                            </div>
                        <% } %>
                        
                        <form action="${pageContext.request.contextPath}/login" method="post">
                            <div class="mb-3">
                                <label class="form-label">角色（role）</label>
                                <select class="form-select" name="type">
                                    <option value="user">普通用户（normal user）</option>
                                    <option value="admin">管理员（Administrator）</option>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label for="username" class="form-label">用户名（username）</label>
                                <input type="text" class="form-control" id="username" name="username" required>
                            </div>
                            <div class="mb-3">
                                <label for="password" class="form-label">密码（password）</label>
                                <input type="password" class="form-control" id="password" name="password" required>
                            </div>
                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-primary btn-lg">登 录（login）</button>
                            </div>
                        </form>
                        <div class="text-center mt-3">
                            <a href="${pageContext.request.contextPath}/register" class="text-decoration-none">普通用户注册（normal user registration）</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>