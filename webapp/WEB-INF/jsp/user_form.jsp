<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "user"); %>
<%@ include file="common/head.jsp" %>

<s:actionerror/>

<div class="card" style="max-width:520px;">
    <h2>编辑用户<small>可修改姓名与角色</small></h2>
    <s:if test="user == null">
        <div class="empty">用户不存在</div>
        <p><a class="btn gray" href="user_list.action">返回列表</a></p>
    </s:if>
    <s:else>
        <form action="user_save.action" method="post">
            <input type="hidden" name="user.id" value="${user.id}">
            <div class="form-grid" style="grid-template-columns:1fr;">
                <div class="field">
                    <label>用户名（不可修改）</label>
                    <input type="text" value="${user.username}" disabled>
                </div>
                <div class="field">
                    <label>真实姓名 *</label>
                    <input type="text" name="user.realName" value="${user.realName}" required>
                </div>
                <div class="field">
                    <label>角色 *</label>
                    <select name="user.role">
                        <option value="admin" <s:if test='user.role == "admin"'>selected</s:if>>管理员</option>
                        <option value="user" <s:if test='user.role == "user"'>selected</s:if>>普通用户</option>
                    </select>
                </div>
            </div>
            <div class="form-actions">
                <button class="btn" type="submit">保 存</button>
                <a class="btn gray" href="user_list.action">返回列表</a>
            </div>
        </form>
    </s:else>
</div>
<%@ include file="common/foot.jsp" %>
