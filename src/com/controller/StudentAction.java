package com.controller;

import com.service.StudentService;
import com.entity.ClassStat;
import com.entity.MajorStat;
import com.entity.Overview;
import com.entity.ScoreStat;
import com.entity.Student;
import com.entity.StudentFilter;
import com.util.PageBean;

import java.util.List;

/**
 * 学生信息管理：首页概览、列表分页、增删改、统计
 */
public class StudentAction extends BaseAction {

    private static final long serialVersionUID = 1L;

    private StudentService studentService = new StudentService();

    private PageBean<Student> pageBean = new PageBean<Student>();
    private Student student;
    private Long id;
    private int pageNo = 1;
    private int pageSize = 10;
    private String keyword;
    private String className;
    private StudentFilter filter = new StudentFilter();

    private List<String> classList;
    private List<String> majorList;
    private List<ClassStat> classStats;
    private List<ScoreStat> scoreStats;
    private List<MajorStat> majorStats;
    private Overview overview;

    /** 首页概览 */
    public String home() {
        overview = studentService.overview();
        classStats = studentService.statByClass();
        scoreStats = studentService.statByScore();
        return "home";
    }

    /** 分页列表 */
    public String list() {
        int total = studentService.count(keyword, className, filter);
        pageBean.setPageNo(pageNo);
        pageBean.setPageSize(pageSize);
        pageBean.setTotalCount(total);
        pageBean.setData(studentService.findByPage(keyword, className, filter, pageBean.getStartIndex(), pageBean.getPageSize()));
        classList = studentService.findAllClassNames();
        majorList = studentService.findAllMajors();
        return "list";
    }

    /** 进入新增页面（仅管理员） */
    public String toAdd() {
        if (!isAdmin()) {
            setFlashMsg("只有管理员可以新增学生");
            return SUCCESS;
        }
        student = new Student();
        student.setGender("男");
        student.setChinese(0.0);
        student.setMath(0.0);
        student.setEnglish(0.0);
        loadSelects();
        return "form";
    }

    /** 进入编辑页面（仅管理员） */
    public String toEdit() {
        if (!isAdmin()) {
            setFlashMsg("只有管理员可以修改学生信息");
            return SUCCESS;
        }
        student = studentService.findById(id);
        if (student == null) {
            addActionError("该学生不存在或已被删除");
            return "form";
        }
        loadSelects();
        return "form";
    }

    /** 保存（新增 / 修改，仅管理员） */
    public String save() {
        if (!isAdmin()) {
            setFlashMsg("只有管理员可以修改学生数据");
            return SUCCESS;
        }
        if (student == null) {
            addActionError("提交数据为空");
            return INPUT;
        }
        if (student.getStuNo() == null || student.getStuNo().trim().isEmpty()) {
            addActionError("学号不能为空");
        } else if (studentService.existsStuNo(student.getStuNo().trim(), student.getId())) {
            addActionError("学号 " + student.getStuNo() + " 已存在");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            addActionError("姓名不能为空");
        }
        if (student.getClassName() == null || student.getClassName().trim().isEmpty()) {
            addActionError("班级不能为空");
        }
        if (student.getAge() != null && (student.getAge() < 1 || student.getAge() > 120)) {
            addActionError("年龄必须在 1 - 120 之间");
        }
        if (badScore(student.getChinese()) || badScore(student.getMath()) || badScore(student.getEnglish())) {
            addActionError("单科成绩必须在 0 - 100 之间");
        }
        if (hasErrors()) {
            loadSelects();
            return INPUT;
        }

        student.setStuNo(student.getStuNo().trim());
        student.setName(student.getName().trim());
        student.setClassName(student.getClassName().trim());
        if (student.getGender() == null || student.getGender().trim().isEmpty()) {
            student.setGender("男");
        }
        // 成绩留空按 0 处理（数据库列不允许 NULL）
        if (student.getChinese() == null) {
            student.setChinese(0.0);
        }
        if (student.getMath() == null) {
            student.setMath(0.0);
        }
        if (student.getEnglish() == null) {
            student.setEnglish(0.0);
        }
        boolean ok;
        if (student.getId() == null) {
            ok = studentService.insert(student) > 0;
            setFlashMsg(ok ? "新增成功，欢迎新同学：" + student.getName() : "新增失败");
        } else {
            ok = studentService.update(student) > 0;
            setFlashMsg(ok ? "修改成功" : "修改失败");
        }
        return ok ? SUCCESS : INPUT;
    }

    /** 删除（仅管理员） */
    public String delete() {
        if (!isAdmin()) {
            setFlashMsg("只有管理员可以删除学生");
            return SUCCESS;
        }
        boolean ok = studentService.delete(id) > 0;
        setFlashMsg(ok ? "删除成功" : "删除失败");
        return SUCCESS;
    }

    /** 统计报表 */
    public String stats() {
        overview = studentService.overview();
        classStats = studentService.statByClass();
        scoreStats = studentService.statByScore();
        majorStats = studentService.statByMajor();
        return "stats";
    }

    private boolean badScore(Double score) {
        return score != null && (score < 0 || score > 100);
    }

    private void loadSelects() {
        classList = studentService.findAllClassNames();
        majorList = studentService.findAllMajors();
    }

    public PageBean<Student> getPageBean() {
        return pageBean;
    }

    public void setPageBean(PageBean<Student> pageBean) {
        this.pageBean = pageBean;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public List<String> getClassList() {
        return classList;
    }

    public StudentFilter getFilter() {
        return filter;
    }

    public void setFilter(StudentFilter filter) {
        this.filter = filter == null ? new StudentFilter() : filter;
    }

    public List<String> getMajorList() {
        return majorList;
    }

    public List<ClassStat> getClassStats() {
        return classStats;
    }

    public List<ScoreStat> getScoreStats() {
        return scoreStats;
    }

    public List<MajorStat> getMajorStats() {
        return majorStats;
    }

    public Overview getOverview() {
        return overview;
    }
}
