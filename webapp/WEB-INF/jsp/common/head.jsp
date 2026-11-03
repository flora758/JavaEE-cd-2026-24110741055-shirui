<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
    String nav = (String) request.getAttribute("nav");
    if (nav == null) {
        nav = "";
    }
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>学生信息管理系统</title>
    <style>
        * { box-sizing: border-box; }
        body {
            margin: 0;
            background: #f2f5fa;
            color: #1f2937;
            font-family: "Microsoft YaHei", "PingFang SC", "Helvetica Neue", Arial, sans-serif;
            font-size: 14px;
        }
        a { color: #2563eb; text-decoration: none; }
        .navbar {
            height: 60px;
            background: linear-gradient(90deg, #1e3a8a, #2563eb);
            color: #fff;
            display: flex;
            align-items: center;
            padding: 0 26px;
            box-shadow: 0 2px 10px rgba(30, 58, 138, .25);
        }
        .navbar .logo { font-size: 18px; font-weight: 700; letter-spacing: 1px; margin-right: 32px; }
        .navbar .menu a {
            color: #dbeafe;
            padding: 8px 16px;
            border-radius: 6px;
            margin-right: 6px;
            transition: background .2s;
        }
        .navbar .menu a:hover { background: rgba(255, 255, 255, .14); color: #fff; }
        .navbar .menu a.on { background: rgba(255, 255, 255, .22); color: #fff; font-weight: 600; }
        .navbar .right { margin-left: auto; display: flex; align-items: center; gap: 14px; font-size: 13px; }
        .navbar .right .uname { color: #e0e7ff; }
        .navbar .right .tag {
            background: rgba(255, 255, 255, .2);
            padding: 2px 8px;
            border-radius: 10px;
            font-size: 12px;
        }
        .navbar .right a { color: #fff; opacity: .85; }

        .container { max-width: 1180px; margin: 24px auto; padding: 0 18px 40px; }
        .card {
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 2px 14px rgba(15, 23, 42, .07);
            padding: 20px 22px;
            margin-bottom: 20px;
        }
        .card h2 { margin: 0 0 16px; font-size: 16px; color: #111827; }
        .card h2 small { font-weight: 400; color: #6b7280; font-size: 12px; margin-left: 8px; }

        .grid4 { display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; }
        .grid2 { display: grid; grid-template-columns: 1.2fr 1fr; gap: 20px; }
        @media (max-width: 900px) { .grid4 { grid-template-columns: repeat(2, 1fr); } .grid2 { grid-template-columns: 1fr; } }

        .stat {
            background: linear-gradient(135deg, #2563eb, #3b82f6);
            color: #fff; border-radius: 12px; padding: 18px 20px;
            box-shadow: 0 4px 14px rgba(37, 99, 235, .25);
        }
        .stat.green { background: linear-gradient(135deg, #059669, #10b981); box-shadow: 0 4px 14px rgba(5, 150, 105, .25); }
        .stat.orange { background: linear-gradient(135deg, #d97706, #f59e0b); box-shadow: 0 4px 14px rgba(217, 119, 6, .25); }
        .stat.purple { background: linear-gradient(135deg, #7c3aed, #8b5cf6); box-shadow: 0 4px 14px rgba(124, 58, 237, .25); }
        .stat .label { font-size: 13px; opacity: .9; }
        .stat .value { font-size: 30px; font-weight: 700; margin-top: 6px; }
        .stat .sub { font-size: 12px; opacity: .85; margin-top: 4px; }

        table { width: 100%; border-collapse: collapse; font-size: 13px; }
        th, td { padding: 10px 12px; border-bottom: 1px solid #eef2f7; text-align: left; }
        th { background: #f8fafc; color: #64748b; font-weight: 600; font-size: 12px; }
        tbody tr:hover { background: #f8fbff; }

        .btn {
            display: inline-block; padding: 7px 14px; border-radius: 6px; border: none;
            background: #2563eb; color: #fff; cursor: pointer; font-size: 13px;
            transition: opacity .2s; font-family: inherit;
        }
        .btn:hover { opacity: .88; color: #fff; }
        .btn.gray { background: #64748b; }
        .btn.red { background: #dc2626; }
        .btn.green { background: #16a34a; }
        .btn.orange { background: #ea580c; }
        .btn.mini { padding: 4px 9px; font-size: 12px; }

        input[type=text], input[type=password], input[type=number], select, textarea {
            padding: 8px 10px; border: 1px solid #d5dbe4; border-radius: 6px;
            font-size: 13px; font-family: inherit; outline: none; background: #fff; color: #1f2937;
        }
        input:focus, select:focus, textarea:focus { border-color: #2563eb; }
        .search-bar { display: flex; gap: 10px; align-items: center; flex-wrap: wrap; }
        .search-bar .grow { flex: 1; min-width: 220px; }

        .form-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 16px 20px; }
        @media (max-width: 900px) { .form-grid { grid-template-columns: repeat(2, 1fr); } }
        .form-grid .field { display: flex; flex-direction: column; gap: 6px; }
        .form-grid label { font-size: 13px; color: #4b5563; }
        .form-grid input, .form-grid select, .form-grid textarea { width: 100%; }
        .form-actions { margin-top: 22px; display: flex; gap: 12px; }

        .bar-wrap { margin-bottom: 14px; }
        .bar-head { display: flex; justify-content: space-between; font-size: 13px; margin-bottom: 6px; }
        .bar { height: 14px; background: #eef2f7; border-radius: 8px; overflow: hidden; }
        .bar > span { display: block; height: 100%; border-radius: 8px; }

        .empty { text-align: center; color: #94a3b8; padding: 40px 0; }
        .msg-ok {
            background: #ecfdf5; color: #047857; border: 1px solid #a7f3d0;
            padding: 9px 14px; border-radius: 6px; margin-bottom: 16px; font-size: 13px;
        }
        .errorMessage { color: #dc2626; list-style: none; padding: 0; margin: 0 0 12px; font-size: 13px; }
        .errorMessage li { background: #fef2f2; border: 1px solid #fecaca; padding: 8px 12px; border-radius: 6px; margin-bottom: 6px; }
        .pager { margin-top: 18px; display: flex; gap: 8px; align-items: center; flex-wrap: wrap; font-size: 13px; color: #64748b; }
        .pager .page-btn { padding: 5px 11px; border: 1px solid #d5dbe4; border-radius: 6px; background: #fff; color: #374151; }
        .pager .page-btn.cur { background: #2563eb; color: #fff; border-color: #2563eb; }
        .tag-gender { padding: 2px 8px; border-radius: 10px; font-size: 12px; }
        .tag-gender.m { background: #dbeafe; color: #1d4ed8; }
        .tag-gender.f { background: #fce7f3; color: #be185d; }
        .badge { padding: 2px 9px; border-radius: 10px; font-size: 12px; }
        .badge.ok { background: #dcfce7; color: #15803d; }
        .badge.off { background: #fee2e2; color: #b91c1c; }
        .badge.role { background: #ede9fe; color: #6d28d9; }

        /* 登录页 */
        .auth-body {
            background: linear-gradient(135deg, #1e3a8a, #2563eb 55%, #38bdf8);
            min-height: 100vh; display: flex; align-items: center; justify-content: center;
        }
        .auth-box {
            width: 380px; background: #fff; border-radius: 14px; padding: 34px 32px;
            box-shadow: 0 18px 45px rgba(15, 23, 42, .28);
        }
        .auth-box h1 { margin: 0 0 4px; font-size: 21px; text-align: center; color: #111827; }
        .auth-box p.sub { margin: 0 0 24px; text-align: center; color: #6b7280; font-size: 13px; }
        .auth-box .field { margin-bottom: 14px; }
        .auth-box .field input { width: 100%; }
        .auth-box .btn { width: 100%; padding: 10px; font-size: 15px; }
        .auth-box .foot { margin-top: 16px; text-align: center; font-size: 13px; color: #6b7280; }
    </style>
</head>
<body>
<div class="navbar">
    <div class="logo">学生信息管理系统</div>
    <div class="menu">
        <a href="<%=ctx%>/home.action" class="<%=("home".equals(nav) ? "on" : "")%>">首页概览</a>
        <a href="<%=ctx%>/student_list.action" class="<%=("student".equals(nav) ? "on" : "")%>">学生管理</a>
        <a href="<%=ctx%>/student_stats.action" class="<%=("stats".equals(nav) ? "on" : "")%>">成绩统计</a>
        <s:if test="admin">
            <a href="<%=ctx%>/user_list.action" class="<%=("user".equals(nav) ? "on" : "")%>">用户管理</a>
        </s:if>
    </div>
    <div class="right">
        <span class="uname">${loginUser.realName}</span>
        <span class="tag">${loginUser.roleText}</span>
        <a href="<%=ctx%>/logout.action">退出</a>
    </div>
</div>
<div class="container">
