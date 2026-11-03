package com.dao;

import com.entity.User;
import com.util.DBUtil;
import com.util.DataAccessException;
import com.util.MD5Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户数据访问层
 */
public class UserDao {

    /** 登录校验：账号密码正确返回 User，账号或密码不匹配返回 null，数据库故障抛 DataAccessException */
    public User login(String username, String password) {
        String sql = "SELECT id, username, password, real_name, role, status, create_time "
                + "FROM t_user WHERE username = ? AND password = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, MD5Util.md5(password));
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("登录查询失败：" + e.getMessage(), e);
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return null;
    }

    public User findById(Long id) {
        String sql = "SELECT id, username, password, real_name, role, status, create_time FROM t_user WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return null;
    }

    public boolean existsUsername(String username) {
        String sql = "SELECT COUNT(*) FROM t_user WHERE username = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("用户名查重失败：" + e.getMessage(), e);
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return false;
    }

    /** 注册：默认普通用户；数据库故障抛 DataAccessException */
    public int insert(User u) {
        String sql = "INSERT INTO t_user(username, password, real_name, role, status) VALUES (?,?,?,?,1)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, MD5Util.md5(u.getPassword()));
            ps.setString(3, u.getRealName());
            ps.setString(4, u.getRole() == null ? User.ROLE_USER : u.getRole());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("注册写入失败：" + e.getMessage(), e);
        } finally {
            DBUtil.close(null, ps, conn);
        }
    }

    public List<User> findAll(String keyword) {
        StringBuilder sql = new StringBuilder(
                "SELECT id, username, password, real_name, role, status, create_time FROM t_user WHERE 1=1 ");
        if (keyword != null && keyword.trim().length() > 0) {
            sql.append(" AND (username LIKE ? OR real_name LIKE ?) ");
        }
        sql.append(" ORDER BY id DESC");
        List<User> list = new ArrayList<User>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            if (keyword != null && keyword.trim().length() > 0) {
                String kw = "%" + keyword.trim() + "%";
                ps.setString(1, kw);
                ps.setString(2, kw);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /** 启停账号 */
    public int updateStatus(Long id, int status) {
        return executeUpdate("UPDATE t_user SET status = ? WHERE id = ?", status, id);
    }

    /** 重置密码为 123456 */
    public int resetPassword(Long id) {
        return executeUpdate("UPDATE t_user SET password = ? WHERE id = ?", MD5Util.md5("123456"), id);
    }

    public int delete(Long id) {
        return executeUpdate("DELETE FROM t_user WHERE id = ?", id);
    }

    /** 修改资料（真实姓名 + 角色 + 用户名） */
    public int update(User u) {
        String sql = "UPDATE t_user SET real_name = ?, role = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, u.getRealName());
            ps.setString(2, u.getRole());
            ps.setLong(3, u.getId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    public int countAdmins() {
        String sql = "SELECT COUNT(*) FROM t_user WHERE role = 'admin' AND status = 1";
        Connection conn = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            st = conn.createStatement();
            rs = st.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, st, conn);
        }
        return 0;
    }

    private int executeUpdate(String sql, Object... params) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getLong("id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setRealName(rs.getString("real_name"));
        u.setRole(rs.getString("role"));
        u.setStatus(rs.getInt("status"));
        u.setCreateTime(rs.getTimestamp("create_time"));
        return u;
    }
}
