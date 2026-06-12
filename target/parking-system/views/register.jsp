<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>注册（Registration ） - 停车场管理系统（parking lot management system）</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #eea 0%, #8765 100%);
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .card {
            border-radius: 1rem;
            box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.15);
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-6 col-lg-5">
                <div class="card">
                    <div class="card-body p-5">
                        <h3 class="text-center mb-4">用户注册(user registration)</h3>
                        
                        <% if(request.getAttribute("error") != null) { %>
                            <div class="alert alert-danger" role="alert">
                                <%= request.getAttribute("error") %>
                            </div>
                        <% } %>
                        
                        <form action="${pageContext.request.contextPath}/register" method="post">
                            <div class="mb-3">
                                <label class="form-label">用户名（username）</label>
                                <input type="text" class="form-control" name="username" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">密码(password)</label>
                                <input type="password" class="form-control" name="password" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">手机号( mobile number )</label>
                                <input type="text" class="form-control" name="phone" required>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">注册类型(Registration type)</label>
                                <select class="form-select" name="cardType">
                                    <option value="TIMES">次卡用户(secondary card user)</option>
                                    <option value="MONTHLY">月卡用户(Monthly card user)</option>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label class="form-label">车牌号 (初始绑定)( mobile number Initial binding)</label>
                                <input type="text" class="form-control" name="licensePlate" required placeholder="例如(example)：京A88888">
                            </div>
                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-success btn-lg">注 册( registration)</button>
                            </div>
                        </form>
                        <div class="text-center mt-3">
                            <a href="${pageContext.request.contextPath}/views/login.jsp" class="text-decoration-none">已有账号？去登录(Existing account?Log in)</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>