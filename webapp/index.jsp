<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // 入口：直接跳转到首页（未登录会被登录拦截器引导到登录页）
    response.sendRedirect(request.getContextPath() + "/home.action");
%>
