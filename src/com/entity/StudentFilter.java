package com.entity;

/**
 * 学生列表表头筛选条件（字段均为可选，空值表示不筛选）
 */
public class StudentFilter {

    private String stuNo;
    private String name;
    private String gender;
    private String minAge;
    private String className;
    private String major;
    private String minChinese;
    private String minMath;
    private String minEnglish;
    private String minAvg;
    private String level;
    private String phone;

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

    public String getMinAge() {
        return minAge;
    }

    public void setMinAge(String minAge) {
        this.minAge = minAge;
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

    public String getMinChinese() {
        return minChinese;
    }

    public void setMinChinese(String minChinese) {
        this.minChinese = minChinese;
    }

    public String getMinMath() {
        return minMath;
    }

    public void setMinMath(String minMath) {
        this.minMath = minMath;
    }

    public String getMinEnglish() {
        return minEnglish;
    }

    public void setMinEnglish(String minEnglish) {
        this.minEnglish = minEnglish;
    }

    public String getMinAvg() {
        return minAvg;
    }

    public void setMinAvg(String minAvg) {
        this.minAvg = minAvg;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
