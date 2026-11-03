package com.entity;

import java.util.Date;

/**
 * 学生实体
 */
public class Student {

    private Long id;
    private String stuNo;
    private String name;
    private String gender;
    private Integer age;
    private String className;
    private String major;
    private String phone;
    private String email;
    private String address;
    private Double chinese;
    private Double math;
    private Double english;
    private Date createTime;

    public double getTotalScore() {
        return nvl(chinese) + nvl(math) + nvl(english);
    }

    public double getAvgScore() {
        return getTotalScore() / 3.0;
    }

    public String getAvgScoreText() {
        return String.format("%.1f", getAvgScore());
    }

    /** 等级：优秀/良好/中等/及格/不及格 */
    public String getLevel() {
        double avg = getAvgScore();
        if (avg >= 90) {
            return "优秀";
        }
        if (avg >= 80) {
            return "良好";
        }
        if (avg >= 70) {
            return "中等";
        }
        if (avg >= 60) {
            return "及格";
        }
        return "不及格";
    }

    private double nvl(Double d) {
        return d == null ? 0.0 : d;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStuNo() {
        return stuNo;
    }

    public void setStuNo(String stuNo) {
        this.stuNo = stuNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getChinese() {
        return chinese;
    }

    public void setChinese(Double chinese) {
        this.chinese = chinese;
    }

    public Double getMath() {
        return math;
    }

    public void setMath(Double math) {
        this.math = math;
    }

    public Double getEnglish() {
        return english;
    }

    public void setEnglish(Double english) {
        this.english = english;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
