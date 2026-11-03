<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<%
    request.setAttribute("nav", "");
%>
<%@ include file="common/head.jsp" %>
<div class="card" style="text-align:center;padding:60px 20px;">
    <div style="font-size:52px;font-weight:700;color:#dc2626;">403</div>
    <h2 style="margin:10px 0 8px;">${errorMsg}</h2>
    <p style="color:#6b7280;">你没有访问该功能的权限，请使用管理员账号登录后重试。</p>
    <p style="margin-top:22px;">
        <a class="btn" href="home.action">返回首页</a>
        <a class="btn gray" href="logout.action">切换账号</a>
    </p>
</div>
<%@ include file="common/foot.jsp" %>
