<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "student"); %>
<%@ include file="common/head.jsp" %>

<s:set var="curClass" value="className"/>

<s:if test="flashMsg != null">
    <div class="msg-ok">${flashMsg}</div>
</s:if>
<s:actionerror/>

<div class="card">
    <form class="search-bar" action="student_list.action" method="get">
        <input class="grow" type="text" name="keyword" value="${keyword}" placeholder="按学号 / 姓名 / 班级 / 专业搜索">
        <select name="className">
            <option value="">全部班级</option>
            <s:iterator value="classList" var="c">
                <option value="<s:property value='#c'/>" <s:if test="#curClass == #c">selected</s:if>><s:property value='#c'/></option>
            </s:iterator>
        </select>
        <button class="btn" type="submit">搜索</button>
        <a class="btn gray" href="student_list.action">重置</a>
        <s:if test="admin">
            <a class="btn green" href="student_toAdd.action">+ 新增学生</a>
        </s:if>
    </form>
</div>

<div class="card">
    <h2>学生列表<small>共 ${pageBean.totalCount} 条记录，第 ${pageBean.pageNo} / ${pageBean.totalPage} 页</small></h2>
    <table>
        <thead>
        <tr>
            <th style="width:46px;">#</th>
            <th>学号</th>
            <th>姓名</th>
            <th>性别</th>
            <th>年龄</th>
            <th>班级</th>
            <th>专业</th>
            <th>语文</th>
            <th>数学</th>
            <th>英语</th>
            <th>平均分</th>
            <th>等级</th>
            <th>联系方式</th>
            <s:if test="admin"><th style="width:130px;">操作</th></s:if>
        </tr>
        </thead>
        <tbody>
        <s:iterator value="pageBean.data" var="s" status="st">
            <tr>
                <td><s:property value="#st.index + 1 + (pageBean.pageNo - 1) * pageBean.pageSize"/></td>
                <td><s:property value="#s.stuNo"/></td>
                <td><strong><s:property value="#s.name"/></strong></td>
                <td>
                    <span class="tag-gender <s:if test='#s.gender == "女"'>f</s:if><s:else>m</s:else>"><s:property value="#s.gender"/></span>
                </td>
                <td><s:property value="#s.age"/></td>
                <td><s:property value="#s.className"/></td>
                <td><s:property value="#s.major"/></td>
                <td><s:property value="#s.chinese"/></td>
                <td><s:property value="#s.math"/></td>
                <td><s:property value="#s.english"/></td>
                <td><s:property value="#s.avgScoreText"/></td>
                <td><s:property value="#s.level"/></td>
                <td><s:property value="#s.phone"/></td>
                <s:if test="admin">
                    <td>
                        <a class="btn mini" href="student_toEdit.action?id=<s:property value='#s.id'/>">编辑</a>
                        <a class="btn mini red" href="student_delete.action?id=<s:property value='#s.id'/>"
                           onclick="return confirm('确定要删除【<s:property value='#s.name'/>】吗？')">删除</a>
                    </td>
                </s:if>
            </tr>
        </s:iterator>
        <s:if test="pageBean.data.isEmpty()">
            <tr>
                <td colspan="14">
                    <div class="empty">没有找到符合条件的学生，换个关键词试试</div>
                </td>
            </tr>
        </s:if>
        </tbody>
    </table>

    <div class="pager">
        <s:if test="pageBean.hasPrev">
            <a class="page-btn" href="student_list.action?pageNo=1&keyword=${keyword}&className=${className}">首页</a>
            <a class="page-btn" href="student_list.action?pageNo=${pageBean.pageNo - 1}&keyword=${keyword}&className=${className}">上一页</a>
        </s:if>
        <span class="page-btn cur">${pageBean.pageNo}</span>
        <s:if test="pageBean.hasNext">
            <a class="page-btn" href="student_list.action?pageNo=${pageBean.pageNo + 1}&keyword=${keyword}&className=${className}">下一页</a>
            <a class="page-btn" href="student_list.action?pageNo=${pageBean.totalPage}&keyword=${keyword}&className=${className}">末页</a>
        </s:if>
        <span style="margin-left:10px;">每页 ${pageBean.pageSize} 条</span>
    </div>
</div>
<%@ include file="common/foot.jsp" %>
