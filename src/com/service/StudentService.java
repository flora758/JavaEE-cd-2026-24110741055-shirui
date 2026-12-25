package com.service;

import com.dao.StudentDao;
import com.entity.ClassStat;
import com.entity.MajorStat;
import com.entity.Overview;
import com.entity.ScoreStat;
import com.entity.Student;
import com.entity.StudentFilter;

import java.util.List;

/**
 * 学生业务服务：编排列表、录入、维护与统计用例。
 * 控制器只处理请求参数与页面结果，SQL 细节留在 DAO。
 */
public class StudentService {

    private final StudentDao studentDao = new StudentDao();

    public int count(String keyword, String className, StudentFilter filter) {
        return studentDao.count(keyword, className, filter);
    }

    public List<Student> findByPage(String keyword, String className, StudentFilter filter, int start, int size) {
        return studentDao.findByPage(keyword, className, filter, start, size);
    }

    public Student findById(Long id) {
        return studentDao.findById(id);
    }

    public boolean existsStuNo(String stuNo, Long excludeId) {
        return studentDao.existsStuNo(stuNo, excludeId);
    }

    public int insert(Student student) {
        return studentDao.insert(student);
    }

    public int update(Student student) {
        return studentDao.update(student);
    }

    public int delete(Long id) {
        return studentDao.delete(id);
    }

    public List<String> findAllClassNames() {
        return studentDao.findAllClassNames();
    }

    public List<String> findAllMajors() {
        return studentDao.findAllMajors();
    }

    public Overview overview() {
        return studentDao.overview();
    }

    public List<ClassStat> statByClass() {
        return studentDao.statByClass();
    }

    public List<ScoreStat> statByScore() {
        return studentDao.statByScore();
    }

    public List<MajorStat> statByMajor() {
        return studentDao.statByMajor();
    }
}
