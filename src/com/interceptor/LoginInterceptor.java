package com.interceptor;

import com.controller.BaseAction;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;
import org.apache.struts2.ServletActionContext;

/**
 * 登录拦截器：未登录跳转到登录页（全局 result name="login"）
 */
public class LoginInterceptor extends AbstractInterceptor {

    private static final long serialVersionUID = 1L;

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        Object user = ServletActionContext.getRequest().getSession().getAttribute(BaseAction.SESSION_USER);
        if (user == null) {
            return "login";
        }
        return invocation.invoke();
    }
}
