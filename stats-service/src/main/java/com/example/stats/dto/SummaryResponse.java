package com.example.stats.dto;

public class SummaryResponse {

    private int count;
    private double mean;
    private double min;
    private double max;

    public SummaryResponse(int count, double mean, double min, double max) {
        this.count = count;
        this.mean = mean;
        this.min = min;
        this.max = max;
    }

    public int getCount() {
        return count;
    }

    public double getMean() {
        return mean;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }
}
