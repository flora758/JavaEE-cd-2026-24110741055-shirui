package com.util;

/**
 * 数据访问异常：数据库连接或 SQL 执行失败时抛出，
 * 用于与“用户名或密码错误”这类业务结果区分，便于给用户明确提示。
 */
public class DataAccessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
