package com.controller;

import com.service.UserService;
import com.entity.User;
import com.util.DataAccessException;
import org.apache.struts2.ServletActionContext;

/**
 * 登录 / 注册 / 退出
 */
public class LoginAction extends BaseAction {

    private static final long serialVersionUID = 1L;

    private UserService userService = new UserService();

    private String username;
    private String password;
    private String confirmPassword;
    private String realName;

    /** 进入登录页 */
    public String toLogin() {
        return SUCCESS;
    }

    /** 提交登录 */
    public String login() {
        String uname = username == null ? "" : username.trim();
        String pwd = password == null ? "" : password.trim();
        username = uname;
        if (uname.isEmpty()) {
            addActionError("请输入用户名");
            return INPUT;
        }
        if (pwd.isEmpty()) {
            addActionError("请输入密码");
            return INPUT;
        }
        User u;
        try {
            u = userService.login(uname, pwd);
        } catch (DataAccessException e) {
            addActionError("登录失败：数据库连接异常，请确认 MySQL 服务已启动且已执行 db/schema.sql 初始化 student_db。");
            return INPUT;
        }
        if (u == null) {
            addActionError("用户名或密码错误，请确认该账号已注册（注册失败时账号不会写入数据库）");
            return INPUT;
        }
        if (u.getStatus() != null && u.getStatus() == 0) {
            addActionError("该账号已被禁用，请联系管理员");
            return INPUT;
        }
        ServletActionContext.getRequest().getSession().setAttribute(SESSION_USER, u);
        ServletActionContext.getRequest().getSession().setAttribute("loginRole", u.getRole());
        return SUCCESS;
    }

    /** 进入注册页 */
    public String toRegister() {
        return SUCCESS;
    }

    /** 提交注册（只能注册普通用户） */
    public String register() {
        String uname = username == null ? "" : username.trim();
        String pwd = password == null ? "" : password.trim();
        String confirm = confirmPassword == null ? "" : confirmPassword.trim();
        username = uname;
        if (uname.length() < 3) {
            addActionError("用户名至少 3 个字符（不能包含首尾空格）");
            return INPUT;
        }
        if (pwd.length() < 6) {
            addActionError("密码至少 6 位（不能包含首尾空格）");
            return INPUT;
        }
        if (!pwd.equals(confirm)) {
            addActionError("两次输入的密码不一致，请重新输入");
            return INPUT;
        }
        try {
            if (userService.existsUsername(uname)) {
                addActionError("该用户名已被占用，请更换一个用户名");
                return INPUT;
            }
            User u = new User();
            u.setUsername(uname);
            u.setPassword(pwd);
            u.setRealName(realName == null || realName.trim().isEmpty() ? uname : realName.trim());
            u.setRole(User.ROLE_USER);
            if (userService.insert(u) > 0) {
                setFlashMsg("注册成功，请使用账号 " + uname + " 登录");
                return SUCCESS;
            }
            addActionError("注册失败：账号未能写入数据库，请稍后重试。");
        } catch (DataAccessException e) {
            if (isDuplicateKey(e)) {
                addActionError("该用户名已被占用，请更换一个用户名");
            } else {
                addActionError("注册失败：数据库连接异常，请确认 MySQL 服务已启动且已执行 db/schema.sql 初始化 student_db。");
            }
        }
        return INPUT;
    }

    /** 判断是否是唯一键冲突（用户名重复） */
    private boolean isDuplicateKey(Throwable e) {
        Throwable t = e;
        while (t != null) {
            if (t instanceof java.sql.SQLIntegrityConstraintViolationException
                    || (t.getMessage() != null && t.getMessage().toLowerCase().contains("duplicate"))) {
                return true;
            }
            t = t.getCause();
        }
        return false;
    }

    /** 退出登录 */
    public String logout() {
        ServletActionContext.getRequest().getSession().invalidate();
        return SUCCESS;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }
}
