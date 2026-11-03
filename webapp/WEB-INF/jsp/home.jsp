<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "home"); %>
<%@ include file="common/head.jsp" %>

<s:if test="flashMsg != null">
    <div class="msg-ok">${flashMsg}</div>
</s:if>

<div class="grid4">
    <div class="stat">
        <div class="label">学生总数</div>
        <div class="value">${overview.studentCount}</div>
        <div class="sub">男 ${overview.maleCount} 人 · 女 ${overview.femaleCount} 人</div>
    </div>
    <div class="stat green">
        <div class="label">班级数量</div>
        <div class="value">${overview.classCount}</div>
        <div class="sub">专业 ${overview.majorCount} 个</div>
    </div>
    <div class="stat orange">
        <div class="label">全体平均分</div>
        <div class="value">${overview.avgScoreText}</div>
        <div class="sub">满分 100 分</div>
    </div>
    <div class="stat purple">
        <div class="label">优秀学生</div>
        <div class="value">${overview.excellentCount}</div>
        <div class="sub">平均分 ≥ 90 分</div>
    </div>
</div>

<div class="grid2" style="margin-top:20px;">
    <div class="card">
        <h2>班级平均分排行<small>按平均分从高到低</small></h2>
        <s:if test="classStats.isEmpty()">
            <div class="empty">暂无数据，请先录入学生信息</div>
        </s:if>
        <s:iterator value="classStats" var="c">
            <div class="bar-wrap">
                <div class="bar-head">
                    <span><s:property value="#c.className"/>（<s:property value="#c.stuCount"/> 人）</span>
                    <span><s:property value="#c.avgScoreText"/> 分</span>
                </div>
                <div class="bar">
                    <span style="width:<s:property value="#c.barWidth"/>%;background:linear-gradient(90deg,#2563eb,#60a5fa)"></span>
                </div>
            </div>
        </s:iterator>
    </div>

    <div class="card">
        <h2>成绩分布<small>按平均分分段统计</small></h2>
        <s:iterator value="scoreStats" var="s">
            <div class="bar-wrap">
                <div class="bar-head">
                    <span><s:property value="#s.label"/></span>
                    <span><s:property value="#s.count"/> 人 · <s:property value="#s.ratioText"/>%</span>
                </div>
                <div class="bar">
                    <span style="width:<s:property value="#s.ratio"/>%;background:<s:property value="#s.color"/>"></span>
                </div>
            </div>
        </s:iterator>
        <p style="margin-top:18px;">
            <a class="btn" href="student_list.action">进入学生管理</a>
            <a class="btn gray" href="student_stats.action">查看完整统计</a>
        </p>
    </div>
</div>
<%@ include file="common/foot.jsp" %>
