package com.entity;

/**
 * 按专业统计的结果
 */
public class MajorStat {

    private String major;
    private int stuCount;
    private double avgScore;

    public String getAvgScoreText() {
        return String.format("%.1f", avgScore);
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getStuCount() {
        return stuCount;
    }

    public void setStuCount(int stuCount) {
        this.stuCount = stuCount;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(double avgScore) {
        this.avgScore = avgScore;
    }
}
