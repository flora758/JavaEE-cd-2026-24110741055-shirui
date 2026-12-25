package com.service;

import com.dao.UserDao;
import com.entity.User;

import java.util.List;

/**
 * 用户与认证业务服务：登录、注册、账号维护和权限保护查询。
 */
public class UserService {

    private final UserDao userDao = new UserDao();

    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    public User findById(Long id) {
        return userDao.findById(id);
    }

    public boolean existsUsername(String username) {
        return userDao.existsUsername(username);
    }

    public int insert(User user) {
        return userDao.insert(user);
    }

    public List<User> findAll(String keyword) {
        return userDao.findAll(keyword);
    }

    public int updateStatus(Long id, int status) {
        return userDao.updateStatus(id, status);
    }

    public int resetPassword(Long id) {
        return userDao.resetPassword(id);
    }

    public int delete(Long id) {
        return userDao.delete(id);
    }

    public int update(User user) {
        return userDao.update(user);
    }

    public int countAdmins() {
        return userDao.countAdmins();
    }
}
