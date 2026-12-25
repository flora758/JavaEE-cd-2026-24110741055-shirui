package com.interceptor;

import com.controller.BaseAction;
import com.entity.User;
import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;
import org.apache.struts2.ServletActionContext;

/**
 * 管理员权限拦截器：非管理员返回 result name="error"
 */
public class AdminInterceptor extends AbstractInterceptor {

    private static final long serialVersionUID = 1L;

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        User user = (User) ServletActionContext.getRequest().getSession().getAttribute(BaseAction.SESSION_USER);
        if (user == null || !user.isAdmin()) {
            ServletActionContext.getRequest().setAttribute("errorMsg", "抱歉，只有管理员可以访问该功能！");
            return "error";
        }
        return invocation.invoke();
    }
}
