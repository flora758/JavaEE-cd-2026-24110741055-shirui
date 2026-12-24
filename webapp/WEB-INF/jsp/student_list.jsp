<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "student"); %>
<%@ include file="common/head.jsp" %>

<%
    // 表头筛选条件拼接到分页链接，保证翻页时筛选不丢失
    StringBuilder fq = new StringBuilder();
    String[] fkeys = {"keyword", "className", "filter.stuNo", "filter.name", "filter.gender",
            "filter.minAge", "filter.className", "filter.major", "filter.minChinese",
            "filter.minMath", "filter.minEnglish", "filter.minAvg", "filter.level", "filter.phone"};
    for (String k : fkeys) {
        String v = request.getParameter(k);
        if (v != null && !v.trim().isEmpty()) {
            try {
                fq.append("&").append(k).append("=").append(java.net.URLEncoder.encode(v.trim(), "UTF-8"));
            } catch (Exception ignore) {
            }
        }
    }
    request.setAttribute("filterQuery", fq.toString());
%>
<style>
    .filter-row th { background: #f1f5fb; padding: 6px 6px; }
    .filter-row input, .filter-row select {
        width: 100%; padding: 4px 6px; font-size: 12px; font-weight: 400;
    }
    .filter-row .filter-btns { display: flex; gap: 6px; }
</style>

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
    <form action="student_list.action" method="get" id="headerFilterForm">
        <input type="hidden" name="keyword" value="${keyword}">
        <input type="hidden" name="className" value="${className}">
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
            <tr class="filter-row">
                <th></th>
                <th><input type="text" name="filter.stuNo" value="${filter.stuNo}" placeholder="学号"></th>
                <th><input type="text" name="filter.name" value="${filter.name}" placeholder="姓名"></th>
                <th>
                    <select name="filter.gender">
                        <option value="">全部</option>
                        <option value="男" <s:if test='filter.gender == "男"'>selected</s:if>>男</option>
                        <option value="女" <s:if test='filter.gender == "女"'>selected</s:if>>女</option>
                    </select>
                </th>
                <th><input type="number" name="filter.minAge" value="${filter.minAge}" placeholder="≥年龄"></th>
                <th>
                    <select name="filter.className">
                        <option value="">全部班级</option>
                        <s:iterator value="classList" var="c">
                            <option value="<s:property value='#c'/>" <s:if test='filter.className == #c'>selected</s:if>><s:property value='#c'/></option>
                        </s:iterator>
                    </select>
                </th>
                <th>
                    <select name="filter.major">
                        <option value="">全部专业</option>
                        <s:iterator value="majorList" var="m">
                            <option value="<s:property value='#m'/>" <s:if test='filter.major == #m'>selected</s:if>><s:property value='#m'/></option>
                        </s:iterator>
                    </select>
                </th>
                <th><input type="number" name="filter.minChinese" value="${filter.minChinese}" placeholder="≥分"></th>
                <th><input type="number" name="filter.minMath" value="${filter.minMath}" placeholder="≥分"></th>
                <th><input type="number" name="filter.minEnglish" value="${filter.minEnglish}" placeholder="≥分"></th>
                <th><input type="number" name="filter.minAvg" value="${filter.minAvg}" placeholder="≥分"></th>
                <th>
                    <select name="filter.level">
                        <option value="">全部</option>
                        <option value="优秀" <s:if test='filter.level == "优秀"'>selected</s:if>>优秀</option>
                        <option value="良好" <s:if test='filter.level == "良好"'>selected</s:if>>良好</option>
                        <option value="中等" <s:if test='filter.level == "中等"'>selected</s:if>>中等</option>
                        <option value="及格" <s:if test='filter.level == "及格"'>selected</s:if>>及格</option>
                        <option value="不及格" <s:if test='filter.level == "不及格"'>selected</s:if>>不及格</option>
                    </select>
                </th>
                <th>
                    <input type="text" name="filter.phone" value="${filter.phone}" placeholder="联系方式">
                    <s:if test="!admin">
                        <div class="filter-btns" style="margin-top:4px;">
                            <button class="btn mini" type="submit">筛选</button>
                            <a class="btn mini gray" href="student_list.action">清空</a>
                        </div>
                    </s:if>
                </th>
                <s:if test="admin">
                    <th>
                        <div class="filter-btns">
                            <button class="btn mini" type="submit">筛选</button>
                            <a class="btn mini gray" href="student_list.action">清空</a>
                        </div>
                    </th>
                </s:if>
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
    </form>

    <div class="pager">
        <s:if test="pageBean.hasPrev">
            <a class="page-btn" href="student_list.action?pageNo=1${filterQuery}">首页</a>
            <a class="page-btn" href="student_list.action?pageNo=${pageBean.pageNo - 1}${filterQuery}">上一页</a>
        </s:if>
        <span class="page-btn cur">${pageBean.pageNo}</span>
        <s:if test="pageBean.hasNext">
            <a class="page-btn" href="student_list.action?pageNo=${pageBean.pageNo + 1}${filterQuery}">下一页</a>
            <a class="page-btn" href="student_list.action?pageNo=${pageBean.totalPage}${filterQuery}">末页</a>
        </s:if>
        <span style="margin-left:10px;">每页 ${pageBean.pageSize} 条</span>
    </div>
</div>
<%@ include file="common/foot.jsp" %>
