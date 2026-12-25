package com.controller;

import com.entity.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.ServletActionContext;

import java.util.Map;

/**
 * Action 基类：封装登录用户、闪存消息等公共能力
 */
public class BaseAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    public static final String SESSION_USER = "loginUser";
    public static final String SESSION_FLASH = "flashMsg";

    private String flashMsg;

    @SuppressWarnings("unchecked")
    protected Map<String, Object> getSession() {
        return (Map<String, Object>) com.opensymphony.xwork2.ActionContext.getContext().getSession();
    }

    /** 当前登录用户 */
    public User getLoginUser() {
        return (User) ServletActionContext.getRequest().getSession().getAttribute(SESSION_USER);
    }

    /** 是否管理员 */
    public boolean isAdmin() {
        User u = getLoginUser();
        return u != null && u.isAdmin();
    }

    /** 设置一次性提示消息（重定向后仍可显示） */
    protected void setFlashMsg(String msg) {
        getSession().put(SESSION_FLASH, msg);
    }

    /** 读取并清除一次性提示消息 */
    public String getFlashMsg() {
        if (flashMsg == null) {
            Object o = getSession().get(SESSION_FLASH);
            if (o != null) {
                flashMsg = String.valueOf(o);
                getSession().remove(SESSION_FLASH);
            }
        }
        return flashMsg;
    }
}
