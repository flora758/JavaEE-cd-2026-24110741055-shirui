package com.entity;

/**
 * 按班级统计的结果
 */
public class ClassStat {

    private String className;
    private int stuCount;
    private double avgScore;
    private double maxTotal;
    private double minTotal;
    private double passRate;

    public String getAvgScoreText() {
        return String.format("%.1f", avgScore);
    }

    public String getPassRateText() {
        return String.format("%.1f", passRate);
    }

    /** 进度条宽度（按平均分占 100 分的比例） */
    public String getBarWidth() {
        return String.format("%.1f", Math.min(avgScore, 100.0));
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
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

    public double getMaxTotal() {
        return maxTotal;
    }

    public void setMaxTotal(double maxTotal) {
        this.maxTotal = maxTotal;
    }

    public double getMinTotal() {
        return minTotal;
    }

    public void setMinTotal(double minTotal) {
        this.minTotal = minTotal;
    }

    public double getPassRate() {
        return passRate;
    }

    public void setPassRate(double passRate) {
        this.passRate = passRate;
    }
}
