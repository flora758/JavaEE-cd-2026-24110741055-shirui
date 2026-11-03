package com.entity;

import java.util.Date;

/**
 * 系统用户（管理员 / 普通用户）
 */
public class User {

    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_USER = "user";

    private Long id;
    private String username;
    private String password;
    private String realName;
    private String role = ROLE_USER;
    /** 1 正常 0 禁用 */
    private Integer status = 1;
    private Date createTime;

    public boolean isAdmin() {
        return ROLE_ADMIN.equals(role);
    }

    public String getRoleText() {
        return isAdmin() ? "管理员" : "普通用户";
    }

    public String getStatusText() {
        return status != null && status == 1 ? "正常" : "已禁用";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
