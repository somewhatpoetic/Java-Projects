package com.example.stats.service;

import com.example.stats.dto.SummaryResponse;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class StatsService {

    public SummaryResponse summarize(List<Double> values) {

        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("The list of values must not be null or empty.");
        }

        DoubleSummaryStatistics stats = values.stream()
                .mapToDouble(Double::doubleValue)
                .summaryStatistics();

        int count = (int) stats.getCount();
        double mean = stats.getAverage();
        double min = stats.getMin();
        double max = stats.getMax();

        return new SummaryResponse(count, mean, min, max);
    }

}
