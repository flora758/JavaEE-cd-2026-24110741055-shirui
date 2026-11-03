package com.entity;

/**
 * 按分数段统计的结果
 */
public class ScoreStat {

    private String label;
    private int count;
    private double ratio;
    private String color = "#2563eb";

    public ScoreStat() {
    }

    public ScoreStat(String label, int count, double ratio, String color) {
        this.label = label;
        this.count = count;
        this.ratio = ratio;
        this.color = color;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getRatioText() {
        return String.format("%.1f", ratio);
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
