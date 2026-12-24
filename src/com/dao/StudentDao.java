package com.dao;

import com.entity.ClassStat;
import com.entity.MajorStat;
import com.entity.Overview;
import com.entity.ScoreStat;
import com.entity.Student;
import com.entity.StudentFilter;
import com.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 学生数据访问层（JDBC）
 */
public class StudentDao {

    /**
     * 统计数量（支持关键字与班级筛选）
     */
    public int count(String keyword, String className, StudentFilter filter) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM t_student WHERE 1=1 ");
        List<Object> params = new ArrayList<Object>();
        appendCondition(sql, params, keyword, className, filter);

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            setParams(ps, params);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return 0;
    }

    /**
     * 分页查询
     */
    public List<Student> findByPage(String keyword, String className, StudentFilter filter, int start, int size) {
        StringBuilder sql = new StringBuilder(
                "SELECT id, stu_no, name, gender, age, class_name, major, phone, email, address, "
                        + "chinese, math, english, create_time FROM t_student WHERE 1=1 ");
        List<Object> params = new ArrayList<Object>();
        appendCondition(sql, params, keyword, className, filter);
        sql.append(" ORDER BY id DESC LIMIT ?, ?");
        params.add(start);
        params.add(size);

        List<Student> list = new ArrayList<Student>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            setParams(ps, params);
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

    public Student findById(Long id) {
        if (id == null) {
            return null;
        }
        String sql = "SELECT id, stu_no, name, gender, age, class_name, major, phone, email, address, "
                + "chinese, math, english, create_time FROM t_student WHERE id = ?";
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

    /**
     * 学号是否已存在（excludeId 用于编辑时排除自己）
     */
    public boolean existsStuNo(String stuNo, Long excludeId) {
        String sql = "SELECT COUNT(*) FROM t_student WHERE stu_no = ?";
        if (excludeId != null) {
            sql += " AND id <> ?";
        }
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, stuNo);
            if (excludeId != null) {
                ps.setLong(2, excludeId);
            }
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return false;
    }

    public int insert(Student s) {
        String sql = "INSERT INTO t_student(stu_no, name, gender, age, class_name, major, phone, email, "
                + "address, chinese, math, english) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, s.getStuNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getGender());
            setInt(ps, 4, s.getAge());
            ps.setString(5, s.getClassName());
            ps.setString(6, s.getMajor());
            ps.setString(7, s.getPhone());
            ps.setString(8, s.getEmail());
            ps.setString(9, s.getAddress());
            setDouble(ps, 10, s.getChinese());
            setDouble(ps, 11, s.getMath());
            setDouble(ps, 12, s.getEnglish());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    public int update(Student s) {
        String sql = "UPDATE t_student SET stu_no=?, name=?, gender=?, age=?, class_name=?, major=?, "
                + "phone=?, email=?, address=?, chinese=?, math=?, english=? WHERE id=?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, s.getStuNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getGender());
            setInt(ps, 4, s.getAge());
            ps.setString(5, s.getClassName());
            ps.setString(6, s.getMajor());
            ps.setString(7, s.getPhone());
            ps.setString(8, s.getEmail());
            ps.setString(9, s.getAddress());
            setDouble(ps, 10, s.getChinese());
            setDouble(ps, 11, s.getMath());
            setDouble(ps, 12, s.getEnglish());
            ps.setLong(13, s.getId());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    public int delete(Long id) {
        String sql = "DELETE FROM t_student WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(null, ps, conn);
        }
        return 0;
    }

    /** 首页概览 */
    public Overview overview() {
        String sql = "SELECT COUNT(*) c, COUNT(DISTINCT class_name) cls, COUNT(DISTINCT major) mj, "
                + "IFNULL(AVG((chinese+math+english)/3),0) avg_score, "
                + "SUM(CASE WHEN gender='男' THEN 1 ELSE 0 END) male, "
                + "SUM(CASE WHEN gender='女' THEN 1 ELSE 0 END) female, "
                + "SUM(CASE WHEN (chinese+math+english)/3 >= 90 THEN 1 ELSE 0 END) excellent "
                + "FROM t_student";
        Overview o = new Overview();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                o.setStudentCount(rs.getInt("c"));
                o.setClassCount(rs.getInt("cls"));
                o.setMajorCount(rs.getInt("mj"));
                o.setAvgScore(rs.getDouble("avg_score"));
                o.setMaleCount(rs.getInt("male"));
                o.setFemaleCount(rs.getInt("female"));
                o.setExcellentCount(rs.getInt("excellent"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return o;
    }

    /** 按班级统计 */
    public List<ClassStat> statByClass() {
        String sql = "SELECT class_name, COUNT(*) c, AVG((chinese+math+english)/3) avg_score, "
                + "MAX(chinese+math+english) max_total, MIN(chinese+math+english) min_total, "
                + "SUM(CASE WHEN (chinese+math+english)/3 >= 60 THEN 1 ELSE 0 END) * 100.0 / COUNT(*) pass_rate "
                + "FROM t_student GROUP BY class_name ORDER BY avg_score DESC";
        List<ClassStat> list = new ArrayList<ClassStat>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                ClassStat c = new ClassStat();
                c.setClassName(rs.getString("class_name"));
                c.setStuCount(rs.getInt("c"));
                c.setAvgScore(rs.getDouble("avg_score"));
                c.setMaxTotal(rs.getDouble("max_total"));
                c.setMinTotal(rs.getDouble("min_total"));
                c.setPassRate(rs.getDouble("pass_rate"));
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /** 按分数段统计（基于平均分） */
    public List<ScoreStat> statByScore() {
        String sql = "SELECT "
                + "SUM(CASE WHEN a < 60 THEN 1 ELSE 0 END) s1, "
                + "SUM(CASE WHEN a >= 60 AND a < 70 THEN 1 ELSE 0 END) s2, "
                + "SUM(CASE WHEN a >= 70 AND a < 80 THEN 1 ELSE 0 END) s3, "
                + "SUM(CASE WHEN a >= 80 AND a < 90 THEN 1 ELSE 0 END) s4, "
                + "SUM(CASE WHEN a >= 90 THEN 1 ELSE 0 END) s5, COUNT(*) total "
                + "FROM (SELECT (chinese+math+english)/3 AS a FROM t_student) t";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<ScoreStat> list = new ArrayList<ScoreStat>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            int total = 0;
            int[] counts = new int[5];
            if (rs.next()) {
                for (int i = 0; i < 5; i++) {
                    counts[i] = rs.getInt(i + 1);
                }
                total = rs.getInt("total");
            }
            String[] labels = {"不及格 (0-59)", "及格 (60-69)", "中等 (70-79)", "良好 (80-89)", "优秀 (90-100)"};
            String[] colors = {"#dc2626", "#f59e0b", "#2563eb", "#0ea5e9", "#16a34a"};
            for (int i = 0; i < labels.length; i++) {
                double ratio = total == 0 ? 0 : counts[i] * 100.0 / total;
                list.add(new ScoreStat(labels[i], counts[i], ratio, colors[i]));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    /** 按专业统计 */
    public List<MajorStat> statByMajor() {
        String sql = "SELECT IFNULL(major,'未填写') major, COUNT(*) c, AVG((chinese+math+english)/3) avg_score "
                + "FROM t_student GROUP BY major ORDER BY c DESC";
        List<MajorStat> list = new ArrayList<MajorStat>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                MajorStat m = new MajorStat();
                m.setMajor(rs.getString("major"));
                m.setStuCount(rs.getInt("c"));
                m.setAvgScore(rs.getDouble("avg_score"));
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    public List<String> findAllClassNames() {
        return findSingleColumn("SELECT DISTINCT class_name FROM t_student WHERE class_name IS NOT NULL "
                + "AND class_name <> '' ORDER BY class_name");
    }

    public List<String> findAllMajors() {
        return findSingleColumn("SELECT DISTINCT major FROM t_student WHERE major IS NOT NULL "
                + "AND major <> '' ORDER BY major");
    }

    private List<String> findSingleColumn(String sql) {
        List<String> list = new ArrayList<String>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(rs.getString(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtil.close(rs, ps, conn);
        }
        return list;
    }

    private void appendCondition(StringBuilder sql, List<Object> params, String keyword, String className,
                                 StudentFilter filter) {
        if (keyword != null && keyword.trim().length() > 0) {
            sql.append(" AND (stu_no LIKE ? OR name LIKE ? OR class_name LIKE ? OR major LIKE ?) ");
            String kw = "%" + keyword.trim() + "%";
            params.add(kw);
            params.add(kw);
            params.add(kw);
            params.add(kw);
        }
        if (className != null && className.trim().length() > 0) {
            sql.append(" AND class_name = ? ");
            params.add(className.trim());
        }
        if (filter == null) {
            return;
        }
        appendLike(sql, params, "stu_no", filter.getStuNo());
        appendLike(sql, params, "name", filter.getName());
        if (notBlank(filter.getGender())) {
            sql.append(" AND gender = ? ");
            params.add(filter.getGender().trim());
        }
        appendMinNumber(sql, params, "age", filter.getMinAge());
        appendLike(sql, params, "major", filter.getMajor());
        appendMinNumber(sql, params, "chinese", filter.getMinChinese());
        appendMinNumber(sql, params, "math", filter.getMinMath());
        appendMinNumber(sql, params, "english", filter.getMinEnglish());
        appendMinNumber(sql, params, "(chinese+math+english)/3", filter.getMinAvg());
        appendLevel(sql, params, filter.getLevel());
        appendLike(sql, params, "phone", filter.getPhone());
    }

    private boolean notBlank(String s) {
        return s != null && s.trim().length() > 0;
    }

    private void appendLike(StringBuilder sql, List<Object> params, String column, String value) {
        if (notBlank(value)) {
            sql.append(" AND ").append(column).append(" LIKE ? ");
            params.add("%" + value.trim() + "%");
        }
    }

    private void appendMinNumber(StringBuilder sql, List<Object> params, String expression, String value) {
        if (notBlank(value)) {
            try {
                double num = Double.parseDouble(value.trim());
                sql.append(" AND (").append(expression).append(") >= ? ");
                params.add(num);
            } catch (NumberFormatException ignore) {
                // 非法数字直接忽略该条件，避免影响其它筛选
            }
        }
    }

    private void appendLevel(StringBuilder sql, List<Object> params, String level) {
        if (!notBlank(level)) {
            return;
        }
        String lv = level.trim();
        String avg = "(chinese+math+english)/3";
        if ("优秀".equals(lv)) {
            sql.append(" AND (").append(avg).append(") >= 90 ");
        } else if ("良好".equals(lv)) {
            sql.append(" AND (").append(avg).append(") >= 80 AND (").append(avg).append(") < 90 ");
        } else if ("中等".equals(lv)) {
            sql.append(" AND (").append(avg).append(") >= 70 AND (").append(avg).append(") < 80 ");
        } else if ("及格".equals(lv)) {
            sql.append(" AND (").append(avg).append(") >= 60 AND (").append(avg).append(") < 70 ");
        } else if ("不及格".equals(lv)) {
            sql.append(" AND (").append(avg).append(") < 60 ");
        }
    }

    private void setParams(PreparedStatement ps, List<Object> params) throws SQLException {
        for (int i = 0; i < params.size(); i++) {
            ps.setObject(i + 1, params.get(i));
        }
    }

    private void setInt(PreparedStatement ps, int index, Integer value) throws SQLException {
        if (value == null) {
            ps.setNull(index, java.sql.Types.INTEGER);
        } else {
            ps.setInt(index, value);
        }
    }

    private void setDouble(PreparedStatement ps, int index, Double value) throws SQLException {
        if (value == null) {
            ps.setNull(index, java.sql.Types.DOUBLE);
        } else {
            ps.setDouble(index, value);
        }
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getLong("id"));
        s.setStuNo(rs.getString("stu_no"));
        s.setName(rs.getString("name"));
        s.setGender(rs.getString("gender"));
        s.setAge((Integer) rs.getObject("age"));
        s.setClassName(rs.getString("class_name"));
        s.setMajor(rs.getString("major"));
        s.setPhone(rs.getString("phone"));
        s.setEmail(rs.getString("email"));
        s.setAddress(rs.getString("address"));
        s.setChinese((Double) rs.getObject("chinese"));
        s.setMath((Double) rs.getObject("math"));
        s.setEnglish((Double) rs.getObject("english"));
        s.setCreateTime(rs.getTimestamp("create_time"));
        return s;
    }
}
