package com.example.stats.dto;

import java.util.List;

public class SummaryRequest {

    private List<Double> values;

    public SummaryRequest() {
    }

    public SummaryRequest(List<Double> values) {
        this.values = values;
    }

    public List<Double> getValues() {
        return values;
    }

    public void setValues(List<Double> values) {
        this.values = values;
    }

}
