# 班级学生成绩管理系统

> 《JAVA EE及高级开发》课程设计 · 题目：班级学生成绩管理：教师录入 / 学生查询 / 平均分 / 及格率

| 项目 | 内容 |
| --- | --- |
| 课程 | Java EE及高级开发课程设计 |
| 抽题编号 | J.4A |
| 仓库 | https://github.com/flora758/JavaEE-cd-2026-24110741055-shirui.git |
| 姓名 / 学号 / 班级 | 施瑞 / 24110741055 / 2024级软件工程1班 |
| 当前版本 | v1.0（答辩版本，Git 标签 `v1.0`） |
| 实验周期 | 2026-12-20 — 2026-12-25 |

## 这个系统做什么

面向两类角色：管理员（教师）负责学生信息的录入、修改、删除与用户管理；普通用户（学生）可做条件查询、分页浏览与统计查看。四个核心功能对应题目的四个验收点：

- **教师录入**：12 字段表单，学号唯一、成绩 0–100、空成绩按 0、年龄 1–120，写操作仅管理员可调用。
- **学生查询**：参数化 LIKE 匹配学号 / 姓名 / 班级 / 专业，PageBean 配合 `LIMIT ?,?` 分页；表头支持学号、姓名、性别、年龄、班级、专业、三科最低分、平均分下限、等级、电话等多条件筛选。
- **平均分**：`(chinese + math + english) / 3`，`Student.getLevel()` 给出优秀 / 良好 / 中等 / 及格 / 不及格。
- **及格率**：班级及格率、5 档分数段、专业统计，由 `SUM(CASE WHEN ...)` 与 `GROUP BY` 在 SQL 层一次算清。

## 技术栈与版本基线

Struts2 2.3.15 + 原生 JDBC + MySQL 8 + JSP / Struts2 标签 + Tomcat 9，JavaEE 8（`javax.*`），JDK 8/11。**无 Maven、无 Spring**。课程基线明确禁用 Tomcat 10+ 与 `jakarta.*`，依赖 jar 全部放在 `webapp/WEB-INF/lib`，`lib/` 下另有 PROVIDED 的 `javax.servlet-api-4.0.1.jar`。

数据库连接由 `src/db.properties` 提供，`DBUtil` 从 classpath 读取配置后用 `DriverManager` 直连（无连接池）；密码经 `MD5Util` 转 32 位小写十六进制，与 MySQL `MD5()` 一致。**真实数据库配置不入库**：仓库只提交 `src/db.properties.template`，复制为 `src/db.properties` 后填写本机账号密码；该文件已在 `.gitignore` 中排除。

## 代码分层（MVC）

| 包 | 职责 | 关键类 |
| --- | --- | --- |
| `com.controller` | HTTP/Action 控制层：接收请求、参数校验、决定页面结果 | `BaseAction`、`StudentAction`、`LoginAction`、`UserAction` |
| `com.service` | 业务层：编排用例、组合校验与数据访问 | `StudentService`、`UserService` |
| `com.dao` | 数据访问层：JDBC、PreparedStatement、分页与聚合 SQL | `StudentDao`、`UserDao` |
| `com.entity` | 实体与展示计算属性 | `Student`、`StudentFilter`、`User`、`Overview` 等 |
| `com.util` / `com.interceptor` | 连接、分页、加密、异常与登录/管理员拦截 | `DBUtil`、`PageBean`、`LoginInterceptor`、`AdminInterceptor` |

> 本项目使用 Struts2，所以 MVC 的 Controller 是 **Struts2 Action**，不是 Servlet；仍然位于 `com.controller` 包中。

## 从零跑起来

```bash
git clone https://github.com/flora758/JavaEE-cd-2026-24110741055-shirui.git
cd JavaEE-cd-2026-24110741055-shirui
copy src\db.properties.template src\db.properties
# 编辑 src\db.properties，填写本机 MySQL 账号密码
mysql -u root -p < db/schema.sql
```

`db/schema.sql` 会创建 `student_db`（utf8mb4）、`t_user` 与 `t_student` 两张表，写入初始账号和 26 条演示学生数据（3 个专业、6 个班级）。脚本含 `DROP TABLE IF EXISTS`，可重复执行；重复执行会重置演示数据。

### 方式 A：命令行构建（无需 Maven）

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
powershell -ExecutionPolicy Bypass -File scripts\build.ps1
```

脚本会编译 `src/`、复制 `struts.xml` 与 `db.properties`，生成 `build/webapp`。把 `build/webapp` 复制到 Tomcat 9 的 `webapps/struts`，启动 Tomcat 后访问：

```
http://localhost:8080/struts/index.jsp
```

### 方式 B：IntelliJ IDEA + Smart Tomcat

仓库保留了最小化的 IDEA 工程配置（`struts.iml`、`.idea/modules.xml`、`.idea/libraries/lib.xml`、`.idea/runConfigurations/Tomcat_struts.xml`），因此用 IDEA 打开**仓库根目录**即可识别 `src`、依赖库与 Smart Tomcat 运行配置。个人工作区 `.idea/workspace.xml` 与 `.idea/dataSources/` 仍未提交。

1. 用 IDEA 打开仓库根目录，等待索引完成；
2. 确认 Project SDK 为 **1.8**、Project language level 为 **8**；
3. 确认 `src/db.properties` 已从模板复制并填入本机 MySQL 密码；
4. 选择运行配置 **Tomcat: struts** 启动，访问 `http://localhost:8083/struts/index.jsp`。

Tomcat 路径、Smart Tomcat 配置项与常见报错处理见 [docs/IDEA运行说明.md](docs/IDEA运行说明.md)。

演示账号：`admin / admin123`（管理员）、`user / 123456`（普通用户）。

7 步验证顺序、常见故障分支（连不上库、404、中文乱码、Tomcat 版本不对）以及配置模板说明，见 [docs/部署说明.docx](docs/部署说明.docx)。

### 方式 C：生成 WAR 部署包

```powershell
powershell -ExecutionPolicy Bypass -File scripts\build.ps1 -War
```

输出 `build/struts.war`，可直接放入 Tomcat 9 的 `webapps/`。**WAR 内含本机 `db.properties`，因此 `.gitignore` 已排除 `*.war`，不要提交或外传。** 教师检查用的可运行界面截图见 [screenshots/](screenshots/)（由 65 条用例实跑时截取）。

## 目录说明

| 路径 | 内容 |
| --- | --- |
| `src/` | 全部 Java 源码（controller / service / dao / entity / util / interceptor）、`struts.xml`、`db.properties.template` |
| `webapp/` | JSP 页面（置于 `WEB-INF/jsp/`）、`web.xml`、`WEB-INF/lib` 依赖 jar |
| `db/schema.sql` | 建库、建表、初始账号与演示数据 |
| `lib/` | 编译期 PROVIDED 的 servlet-api jar |
| `scripts/build.ps1` | JDK 8 命令行编译、`build/webapp` 与可选 `-War` 打包脚本 |
| `docs/` | 课程要求的十项必备材料与答辩材料，见下方索引 |
| `screenshots/` | 实跑界面截图：登录、首页、学生列表、成绩统计 |
| `README.md` / `AI_LOG.md` / `.gitignore` | 根级说明、AI 协作记录、忽略规则 |

## docs 材料索引

课程要求的十项必备材料全部位于 `docs/`：

1. [需求规格说明书](docs/需求规格说明书.docx) — 系统边界、UC01–UC08、FR-01–FR-10、BR-01–BR-12、需求演进记录
2. [架构设计说明书](docs/架构设计说明书.docx) — 五层架构（Controller/Service/DAO）、拦截器契约、ADR-001–ADR-008、设计-代码一致性
3. [数据库设计说明书](docs/数据库设计说明书.docx) — E-R 说明、表结构与索引、统计口径 SQL、表头筛选查询
4. [接口清单](docs/接口清单.docx) — 18 个 `*.action` 契约、参数与统一错误结构
5. [测试用例与报告](docs/测试用例与报告.docx) — 65 条用例、实际结果、D01–D05 缺陷登记与回归
6. [部署说明](docs/部署说明.docx) — 环境前提、复现步骤、验证与故障处理
7. [AI 使用日志](docs/AI使用日志.docx) — L1/L2/L3 边界、9 条 L2 记录、未采纳建议
8. [工程总结报告](docs/工程总结报告.docx) — 成果、决策复盘、问题定位、答辩准备
9. [答辩 PPT](docs/答辩PPT.pptx) — 11 页，覆盖设计陈述、系统演示与 AI 使用说明
10. [v1.0 发布说明](docs/v1.0发布说明.docx) + Git 标签 `v1.0` — 共同承担发布包

补充材料：

- [实验汇报 PPT（10 页）](docs/实验汇报PPT.pptx)
- [IDEA 运行说明](docs/IDEA运行说明.md)
- [演示脚本（操作与时间清单）](docs/演示脚本.md)
- [AI 使用说明](docs/AI使用说明.md)
- [测试执行摘要](docs/测试执行摘要.md)
- [课程要求对照自查与整改记录](docs/课程要求对照自查与整改记录.md)
- [教师反馈对照整改说明](docs/教师反馈对照整改说明.md)

课程要求“学生成果以仓库为唯一载体”“教师不再接收离线压缩包”，因此本仓库**不生成离线 zip**；`v1.0` 标签、`docs/` 材料与发布说明共同构成发布包。

## 测试与质量说明

- 2026-12-24 实际复核 65 条用例：59 条页面截图 + 6 条命令/接口输出；本轮执行 64 次（TC10/TC15 合并；TC08 为停库配置复核），全部通过。
- 2026-12-25 按教师反馈重构 `controller/service` 后重新编译并回归 63 条自动用例，全部通过；截图与 65 条用例证据见 `screenshots/` 与测试报告。
- 已验证：登录注册、学生 CRUD、关键字/班级查询、表头多条件筛选、分页、平均分/及格率/分数段/专业统计、用户管理、拦截器与 Controller 权限、SQL 注入、MD5、JSP 直访、空库、数据库不可用。
- 缺陷 D01–D05 已修复并回归，详见 [测试用例与报告](docs/测试用例与报告.docx) 第四节。
- 当前已知限制：无连接池；MD5 仅课程作业级；`countAdmins()` 与更新存在理论并发窗口；`%kw%` 前置通配无法利用 `idx_name`；依赖 jar 手工管理。

## AI 工具使用声明

本项目使用过 DeepSeek、DeepSeek Harness、豆包、CodeBuddy、WorkBuddy 五类 AI 工具，按 L1（语法/报错/润色等，README 声明）、L2（需求/架构/数据/接口/重构等，逐条记录）、L3（整包代做、伪造运行结果/测试数据/缺陷记录、照读 AI 答辩稿、隐瞒使用）边界执行。L3 事项未发生。

- L2 逐条记录（9 条）、未采纳建议与原因见 [AI_LOG.md](AI_LOG.md) 与 [docs/AI使用日志.docx](docs/AI使用日志.docx)。
- 测试结论、缺陷登记与运行截图由本人/本轮实际复核产生，不使用 AI 生成“看起来跑过”的结果。
- 答辩陈述与问答用自己的话完成；`演示脚本.md` 是操作与时间清单，不是照读稿。

## 版本与过程说明

- 当前可确认的发布标签为 `v1.0`；`v0.1 / v0.2 / v0.5` 对应的历史提交未保留，仓库不伪造旧提交或旧时间戳。
- 本轮实际执行了课程要求对照审查、代码与配置修复、教师反馈整改、测试复核、文档整改与答辩材料补齐，详见 [课程要求对照自查与整改记录](docs/课程要求对照自查与整改记录.md) 与 [教师反馈对照整改说明](docs/教师反馈对照整改说明.md)。
- 仓库保留了真实发生的 PR #1（`fix/idea-compiler`，2026-12-25 合并）；未虚构其他 PR 数量。

## 已知限制

`src/db.properties` 为本地真实配置、不入库；生产级密钥管理尚未接入；无连接池；`%kw%` 前置通配无法利用 `idx_name`；MD5 仅为课程作业级口令保护；`countAdmins()` 与更新之间理论并发窗口；依赖 jar 手工管理。
