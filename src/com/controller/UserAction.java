package com.controller;

import com.service.UserService;
import com.entity.User;

import java.util.List;

/**
 * 用户管理（仅管理员）
 */
public class UserAction extends BaseAction {

    private static final long serialVersionUID = 1L;

    private UserService userService = new UserService();

    private List<User> users;
    private User user;
    private Long id;
    private String keyword;

    /** 用户列表 */
    public String list() {
        users = userService.findAll(keyword);
        return "list";
    }

    /** 进入编辑页 */
    public String toEdit() {
        user = userService.findById(id);
        if (user == null) {
            setFlashMsg("用户不存在");
            return SUCCESS;
        }
        return "form";
    }

    /** 保存修改 */
    public String save() {
        if (user == null || user.getId() == null) {
            setFlashMsg("参数错误");
            return SUCCESS;
        }
        if (user.getRealName() == null || user.getRealName().trim().isEmpty()) {
            addActionError("姓名不能为空");
        }
        if (!User.ROLE_ADMIN.equals(user.getRole()) && !User.ROLE_USER.equals(user.getRole())) {
            addActionError("角色取值非法");
        }
        if (hasErrors()) {
            return INPUT;
        }
        // 不允许把最后一个管理员降为普通用户
        User old = userService.findById(user.getId());
        if (old != null && old.isAdmin() && !User.ROLE_ADMIN.equals(user.getRole()) && userService.countAdmins() <= 1) {
            addActionError("系统至少需要保留一名管理员");
            return INPUT;
        }
        user.setRealName(user.getRealName().trim());
        boolean ok = userService.update(user) > 0;
        setFlashMsg(ok ? "保存成功" : "保存失败");
        return ok ? SUCCESS : INPUT;
    }

    /** 启用 / 禁用 */
    public String status() {
        User u = userService.findById(id);
        if (u == null) {
            setFlashMsg("用户不存在");
            return SUCCESS;
        }
        if (u.getId().equals(getLoginUser().getId())) {
            setFlashMsg("不能禁用当前登录的账号");
            return SUCCESS;
        }
        int next = (u.getStatus() != null && u.getStatus() == 1) ? 0 : 1;
        if (u.isAdmin() && next == 0 && userService.countAdmins() <= 1) {
            setFlashMsg("系统至少需要保留一名管理员");
            return SUCCESS;
        }
        boolean ok = userService.updateStatus(id, next) > 0;
        setFlashMsg(ok ? (next == 1 ? "已启用该账号" : "已禁用该账号") : "操作失败");
        return SUCCESS;
    }

    /** 重置密码为 123456 */
    public String resetPwd() {
        boolean ok = userService.resetPassword(id) > 0;
        setFlashMsg(ok ? "密码已重置为 123456" : "重置失败");
        return SUCCESS;
    }

    /** 删除用户 */
    public String delete() {
        User u = userService.findById(id);
        if (u == null) {
            setFlashMsg("用户不存在");
            return SUCCESS;
        }
        if (u.getId().equals(getLoginUser().getId())) {
            setFlashMsg("不能删除当前登录的账号");
            return SUCCESS;
        }
        if (u.isAdmin() && userService.countAdmins() <= 1) {
            setFlashMsg("系统至少需要保留一名管理员");
            return SUCCESS;
        }
        boolean ok = userService.delete(id) > 0;
        setFlashMsg(ok ? "删除成功" : "删除失败");
        return SUCCESS;
    }

    public List<User> getUsers() {
        return users;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
}
