<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>注册 - 学生信息管理系统</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
            background: linear-gradient(135deg, #1e3a8a, #2563eb 55%, #38bdf8);
            min-height: 100vh; display: flex; align-items: center; justify-content: center;
        }
        .auth-box {
            width: 400px; background: #fff; border-radius: 14px; padding: 32px;
            box-shadow: 0 18px 45px rgba(15, 23, 42, .28);
        }
        .auth-box h1 { margin: 0 0 4px; font-size: 21px; text-align: center; }
        .auth-box p.sub { margin: 0 0 22px; text-align: center; color: #6b7280; font-size: 13px; }
        .field { margin-bottom: 14px; }
        .field input {
            width: 100%; padding: 10px 12px; border: 1px solid #d5dbe4; border-radius: 6px;
            font-size: 14px; font-family: inherit; outline: none;
        }
        .field input:focus { border-color: #2563eb; }
        .btn { width: 100%; padding: 11px; border: none; border-radius: 6px; background: #16a34a; color: #fff; font-size: 15px; cursor: pointer; font-family: inherit; }
        .btn:hover { opacity: .9; }
        .foot { margin-top: 16px; text-align: center; font-size: 13px; color: #6b7280; }
        .errorMessage { list-style: none; padding: 0; margin: 0 0 14px; font-size: 13px; color: #dc2626; }
        .errorMessage li { background: #fef2f2; border: 1px solid #fecaca; padding: 8px 12px; border-radius: 6px; margin-bottom: 6px; }
        .note { font-size: 12px; color: #94a3b8; margin-top: 14px; text-align: center; }
    </style>
</head>
<body>
<div class="auth-box">
    <h1>注册新账号</h1>
    <p class="sub">注册后为普通用户，可浏览与统计学生数据</p>

    <s:actionerror/>

    <form action="<%=ctx%>/register.action" method="post">
        <div class="field"><input type="text" name="username" value="${username}" placeholder="用户名（至少 3 个字符）"></div>
        <div class="field"><input type="text" name="realName" value="${realName}" placeholder="真实姓名（可选）"></div>
        <div class="field"><input type="password" name="password" placeholder="密码（至少 6 位）"></div>
        <div class="field"><input type="password" name="confirmPassword" placeholder="确认密码"></div>
        <button class="btn" type="submit">注 册</button>
    </form>

    <div class="foot">已有账号？<a href="<%=ctx%>/toLogin.action">返回登录</a></div>
    <div class="note">如需管理员权限，请联系系统管理员分配</div>
</div>
</body>
</html>
