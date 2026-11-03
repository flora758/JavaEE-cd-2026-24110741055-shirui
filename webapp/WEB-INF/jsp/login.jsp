<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>登录 - 学生信息管理系统</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
            background: linear-gradient(135deg, #1e3a8a, #2563eb 55%, #38bdf8);
            min-height: 100vh; display: flex; align-items: center; justify-content: center;
        }
        .auth-box {
            width: 380px; background: #fff; border-radius: 14px; padding: 34px 32px;
            box-shadow: 0 18px 45px rgba(15, 23, 42, .28);
        }
        .auth-box h1 { margin: 0 0 4px; font-size: 21px; text-align: center; color: #111827; }
        .auth-box p.sub { margin: 0 0 24px; text-align: center; color: #6b7280; font-size: 13px; }
        .field { margin-bottom: 14px; }
        .field input {
            width: 100%; padding: 10px 12px; border: 1px solid #d5dbe4; border-radius: 6px;
            font-size: 14px; font-family: inherit; outline: none;
        }
        .field input:focus { border-color: #2563eb; }
        .btn {
            width: 100%; padding: 11px; border: none; border-radius: 6px; background: #2563eb;
            color: #fff; font-size: 15px; cursor: pointer; font-family: inherit;
        }
        .btn:hover { opacity: .9; }
        .foot { margin-top: 16px; text-align: center; font-size: 13px; color: #6b7280; }
        .errorMessage { list-style: none; padding: 0; margin: 0 0 14px; font-size: 13px; color: #dc2626; }
        .errorMessage li { background: #fef2f2; border: 1px solid #fecaca; padding: 8px 12px; border-radius: 6px; margin-bottom: 6px; }
        .msg-ok { background: #ecfdf5; color: #047857; border: 1px solid #a7f3d0; padding: 9px 12px; border-radius: 6px; margin-bottom: 14px; font-size: 13px; }
        .tip { margin-top: 18px; background: #f8fafc; border: 1px dashed #cbd5e1; border-radius: 6px; padding: 10px 12px; font-size: 12px; color: #64748b; line-height: 1.8; }
    </style>
</head>
<body>
<div class="auth-box">
    <h1>学生信息管理系统</h1>
    <p class="sub">请登录后再使用系统功能</p>

    <s:if test="flashMsg != null">
        <div class="msg-ok">${flashMsg}</div>
    </s:if>
    <s:actionerror/>

    <form action="<%=ctx%>/login.action" method="post">
        <div class="field">
            <input type="text" name="username" value="${username}" placeholder="用户名" autocomplete="off">
        </div>
        <div class="field">
            <input type="password" name="password" placeholder="密码">
        </div>
        <button class="btn" type="submit">登 录</button>
    </form>

    <div class="foot">还没有账号？<a href="<%=ctx%>/toRegister.action">立即注册</a></div>

    <div class="tip">
        演示账号：<br>
        管理员：admin / admin123（可增删改学生、管理用户）<br>
        普通用户：user / 123456（仅可查看与统计）
    </div>
</div>
</body>
</html>
