<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "student"); %>
<%@ include file="common/head.jsp" %>

<s:actionerror/>

<div class="card">
    <h2>
        <s:if test="student.id == null">新增学生</s:if>
        <s:else>编辑学生信息</s:else>
        <small>带 * 为必填项</small>
    </h2>

    <form action="student_save.action" method="post">
        <input type="hidden" name="student.id" value="${student.id}">

        <div class="form-grid">
            <div class="field">
                <label>学号 *</label>
                <input type="text" name="student.stuNo" value="${student.stuNo}" placeholder="如 2023001" required>
            </div>
            <div class="field">
                <label>姓名 *</label>
                <input type="text" name="student.name" value="${student.name}" placeholder="学生姓名" required>
            </div>
            <div class="field">
                <label>性别</label>
                <div style="display:flex;gap:18px;align-items:center;height:34px;">
                    <label><input type="radio" name="student.gender" value="男"
                                  <s:if test='student.gender == "男"'>checked</s:if>> 男</label>
                    <label><input type="radio" name="student.gender" value="女"
                                  <s:if test='student.gender == "女"'>checked</s:if>> 女</label>
                </div>
            </div>

            <div class="field">
                <label>年龄</label>
                <input type="number" name="student.age" value="${student.age}" min="1" max="120" placeholder="18">
            </div>
            <div class="field">
                <label>班级 *</label>
                <input type="text" name="student.className" value="${student.className}" list="classOptions"
                       placeholder="如 计算机1班" required>
                <datalist id="classOptions">
                    <s:iterator value="classList" var="c">
                        <option value="<s:property value='#c'/>"></option>
                    </s:iterator>
                </datalist>
            </div>
            <div class="field">
                <label>专业</label>
                <input type="text" name="student.major" value="${student.major}" list="majorOptions" placeholder="如 计算机科学与技术">
                <datalist id="majorOptions">
                    <s:iterator value="majorList" var="m">
                        <option value="<s:property value='#m'/>"></option>
                    </s:iterator>
                </datalist>
            </div>

            <div class="field">
                <label>联系电话</label>
                <input type="text" name="student.phone" value="${student.phone}" placeholder="手机号">
            </div>
            <div class="field">
                <label>电子邮箱</label>
                <input type="text" name="student.email" value="${student.email}" placeholder="name@example.com">
            </div>
            <div class="field">
                <label>家庭住址</label>
                <input type="text" name="student.address" value="${student.address}" placeholder="省 / 市 / 区">
            </div>

            <div class="field">
                <label>语文成绩（0-100）</label>
                <input type="number" step="0.5" name="student.chinese" value="${student.chinese}">
            </div>
            <div class="field">
                <label>数学成绩（0-100）</label>
                <input type="number" step="0.5" name="student.math" value="${student.math}">
            </div>
            <div class="field">
                <label>英语成绩（0-100）</label>
                <input type="number" step="0.5" name="student.english" value="${student.english}">
            </div>
        </div>

        <div class="form-actions">
            <button class="btn" type="submit">保 存</button>
            <a class="btn gray" href="student_list.action">返回列表</a>
        </div>
    </form>
</div>
<%@ include file="common/foot.jsp" %>
