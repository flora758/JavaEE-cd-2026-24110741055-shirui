# IntelliJ IDEA 运行说明

> 目标：打开仓库根目录后，能在 IDEA 中编译并用 Tomcat 9 启动系统。
> 这份说明按当前仓库保留的最小 IDEA 工程配置编写。

## 一、仓库已提供的 IDEA 配置

仓库保留了以下项目级配置，避免重新打开工程时找不到源码根、依赖或模块：

- `struts.iml`：把 `src` 标为 Sources，并引用 `webapp/WEB-INF/lib` 与 `lib/javax.servlet-api-4.0.1.jar`。
- `.idea/modules.xml`：把 `struts.iml` 注册为模块。
- `.idea/misc.xml`：项目语言级别 JDK 8，输出目录为 `out/`。
- `.idea/libraries/lib.xml`：运行期依赖库。
- `.idea/encodings.xml`：项目编码 UTF-8。
- `.idea/compiler.xml`：`struts` 模块的 bytecode target 为 1.8。
- `.idea/runConfigurations/Tomcat_struts.xml`：Smart Tomcat 运行配置。

以下文件属于本机/个人状态，不提交：

- `.idea/workspace.xml`
- `.idea/dataSources/`
- `src/db.properties`（真实数据库账号密码）

## 二、首次打开

1. 用 IDEA 打开仓库根目录 `JavaEE-cd-2026-24110741055-shirui`，不是只打开 `src` 或 `webapp`。
2. 等右下角索引完成。
3. 打开 `Project Structure`：
   - Project SDK 选择 **1.8**（本机已配置 JDK 1.8）。
   - Project language level 选择 **8**。
   - Modules 中应能看到 `struts`，`src` 标记为 Sources。
4. 打开 `File → Project Structure → Libraries`，确认存在 `lib`，指向 `webapp/WEB-INF/lib`。
5. 确认 `src/db.properties` 存在；如果不存在，复制：
   ```powershell
   copy src\db.properties.template src\db.properties
   ```
   然后把 `jdbc.username` / `jdbc.password` 改成本机 MySQL 账号密码；不要把该文件提交。
6. 如果还没有数据库，执行：
   ```powershell
   mysql -u root -p < db\schema.sql
   ```
7. 选择右下角运行配置 **Tomcat: struts**，点击运行。地址：
   `http://localhost:8083/struts/index.jsp`

## 三、Smart Tomcat 配置项

如果 `Tomcat: struts` 没有自动出现，可新建 **Smart Tomcat** 配置：

| 项 | 值 |
| --- | --- |
| Tomcat | Apache Tomcat 9.0.121 |
| Tomcat 目录 | `D:\IJ\apache-tomcat-9.0.121-windows-x64\apache-tomcat-9.0.121` |
| Deployment / docBase | `$PROJECT_DIR$/webapp` |
| Context path | `/struts` |
| Port | `8083` |
| Admin port | `8004` |
| 启动前 | Make（Build Project） |

> 必须用 Tomcat 9，不能装 Tomcat 10+；本项目依赖 `javax.servlet.*`，Tomcat 10 使用 `jakarta.*`。

## 四、常见问题

| 现象 | 处理 |
| --- | --- |
| 项目树里没有 `src` 蓝色 Sources 标记 | 打开 `struts.iml` 对应的模块，确认 `src` 已标记 Sources；或检查 `.idea/modules.xml` 是否指向 `struts.iml` |
| 找不到 `javax.servlet.*` | 确认 Project Structure 里有 `lib/javax.servlet-api-4.0.1.jar`，scope 为 PROVIDED；不要把它复制到 `webapp/WEB-INF/lib` |
| 启动时报 `db.properties` 读取失败 / `NullPointerException` | 复制 `src/db.properties.template` 为 `src/db.properties`，并填写本机 MySQL 账号密码 |
| 登录提示“数据库连接异常” | 启动 MySQL，确认 `student_db` 已执行 `db/schema.sql`，检查 `src/db.properties` 的端口、账号、密码 |
| `Public Key Retrieval is not allowed` | `jdbc.url` 保留 `allowPublicKeyRetrieval=true` |
| 时区报错 | `jdbc.url` 保留 `serverTimezone=Asia/Shanghai` |
| 8083 被占用 | 修改 Smart Tomcat 的 Port，并同步修改访问 URL |
| 404 / 页面空白 | 确认上下文是 `/struts`，docBase 是 `webapp`，并且已 Build Project |
| 中文乱码 | 项目编码设置 UTF-8；JSP 与数据库均为 utf8mb4 |
| 没有 Smart Tomcat 插件 | IDEA 插件市场安装 **Smart Tomcat**，或改用仓库的 `scripts/build.ps1` 手工部署 |

## 五、不使用 IDEA 的替代方式

README 的“方式 A”提供命令行构建：

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
powershell -ExecutionPolicy Bypass -File scripts\build.ps1
```

生成的 `build/webapp` 可直接复制到 Tomcat 9 的 `webapps/struts` 下运行。
