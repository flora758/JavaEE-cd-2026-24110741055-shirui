<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<% request.setAttribute("nav", "stats"); %>
<%@ include file="common/head.jsp" %>

<div class="grid4">
    <div class="stat">
        <div class="label">学生总数</div>
        <div class="value">${overview.studentCount}</div>
        <div class="sub">男 ${overview.maleCount} · 女 ${overview.femaleCount}</div>
    </div>
    <div class="stat green">
        <div class="label">班级数量</div>
        <div class="value">${overview.classCount}</div>
        <div class="sub">专业 ${overview.majorCount} 个</div>
    </div>
    <div class="stat orange">
        <div class="label">全体平均分</div>
        <div class="value">${overview.avgScoreText}</div>
        <div class="sub">三科平均分</div>
    </div>
    <div class="stat purple">
        <div class="label">优秀人数</div>
        <div class="value">${overview.excellentCount}</div>
        <div class="sub">平均分 ≥ 90</div>
    </div>
</div>

<div class="card" style="margin-top:20px;">
    <h2>按班级统计<small>平均分、最高/最低总分、及格率</small></h2>
    <table>
        <thead>
        <tr>
            <th>班级</th>
            <th>人数</th>
            <th>平均分</th>
            <th>最高总分</th>
            <th>最低总分</th>
            <th>及格率</th>
            <th style="width:240px;">平均分对比</th>
        </tr>
        </thead>
        <tbody>
        <s:iterator value="classStats" var="c">
            <tr>
                <td><strong><s:property value="#c.className"/></strong></td>
                <td><s:property value="#c.stuCount"/></td>
                <td><s:property value="#c.avgScoreText"/></td>
                <td><s:property value="#c.maxTotal"/></td>
                <td><s:property value="#c.minTotal"/></td>
                <td><s:property value="#c.passRateText"/>%</td>
                <td>
                    <div class="bar">
                        <span style="width:<s:property value="#c.barWidth"/>%;background:linear-gradient(90deg,#2563eb,#60a5fa)"></span>
                    </div>
                </td>
            </tr>
        </s:iterator>
        <s:if test="classStats.isEmpty()">
            <tr><td colspan="7"><div class="empty">暂无数据</div></td></tr>
        </s:if>
        </tbody>
    </table>
</div>

<div class="grid2">
    <div class="card">
        <h2>按分数段统计<small>基于三科平均分</small></h2>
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
    </div>

    <div class="card">
        <h2>按专业统计<small>人数与平均分</small></h2>
        <table>
            <thead>
            <tr><th>专业</th><th>人数</th><th>平均分</th></tr>
            </thead>
            <tbody>
            <s:iterator value="majorStats" var="m">
                <tr>
                    <td><s:property value="#m.major"/></td>
                    <td><s:property value="#m.stuCount"/></td>
                    <td><s:property value="#m.avgScoreText"/></td>
                </tr>
            </s:iterator>
            <s:if test="majorStats.isEmpty()">
                <tr><td colspan="3"><div class="empty">暂无数据</div></td></tr>
            </s:if>
            </tbody>
        </table>
    </div>
</div>
<%@ include file="common/foot.jsp" %>
