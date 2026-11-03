<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "user"); %>
<%@ include file="common/head.jsp" %>

<s:if test="flashMsg != null">
    <div class="msg-ok">${flashMsg}</div>
</s:if>
<s:actionerror/>

<div class="card">
    <form class="search-bar" action="user_list.action" method="get">
        <input class="grow" type="text" name="keyword" value="${keyword}" placeholder="按用户名 / 姓名搜索">
        <button class="btn" type="submit">搜索</button>
        <a class="btn gray" href="user_list.action">重置</a>
        <span style="color:#6b7280;">共 ${users.size()} 个账号</span>
    </form>
</div>

<div class="card">
    <h2>用户列表<small>管理员可编辑角色、启用/禁用、重置密码</small></h2>
    <table>
        <thead>
        <tr>
            <th style="width:46px;">#</th>
            <th>用户名</th>
            <th>姓名</th>
            <th>角色</th>
            <th>状态</th>
            <th>创建时间</th>
            <th style="width:230px;">操作</th>
        </tr>
        </thead>
        <tbody>
        <s:iterator value="users" var="u" status="st">
            <tr>
                <td><s:property value="#st.index + 1"/></td>
                <td><strong><s:property value="#u.username"/></strong></td>
                <td><s:property value="#u.realName"/></td>
                <td>
                    <span class="badge role"><s:property value="#u.roleText"/></span>
                </td>
                <td>
                    <s:if test="#u.status == 1">
                        <span class="badge ok">正常</span>
                    </s:if>
                    <s:else>
                        <span class="badge off">已禁用</span>
                    </s:else>
                </td>
                <td><s:date name="#u.createTime" format="yyyy-MM-dd HH:mm"/></td>
                <td>
                    <a class="btn mini" href="user_toEdit.action?id=<s:property value='#u.id'/>">编辑</a>
                    <a class="btn mini orange" href="user_status.action?id=<s:property value='#u.id'/>"
                       onclick="return confirm('确定切换该账号的启用状态吗？')">
                        <s:if test="#u.status == 1">禁用</s:if><s:else>启用</s:else>
                    </a>
                    <a class="btn mini gray" href="user_resetPwd.action?id=<s:property value='#u.id'/>"
                       onclick="return confirm('确定将该账号密码重置为 123456 吗？')">重置密码</a>
                    <a class="btn mini red" href="user_delete.action?id=<s:property value='#u.id'/>"
                       onclick="return confirm('确定删除该账号吗？')">删除</a>
                </td>
            </tr>
        </s:iterator>
        <s:if test="users.isEmpty()">
            <tr><td colspan="7"><div class="empty">没有找到匹配的账号</div></td></tr>
        </s:if>
        </tbody>
    </table>
</div>
<%@ include file="common/foot.jsp" %>
