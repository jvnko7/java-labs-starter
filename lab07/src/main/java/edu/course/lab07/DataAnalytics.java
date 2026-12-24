package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class DataAnalytics {

    public List<DataSample> filterByStatus(List<DataSample> samples, String status) {
        return samples.stream()
                .filter(s -> s.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    public List<String> sortedNormalizedLabels(List<DataSample> samples) {
        return samples.stream()
                .map(s -> s.getLabel().trim().toUpperCase())
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());
    }

    public Map<String, Long> countBySource(List<DataSample> samples) {
        return samples.stream()
                .collect(Collectors.groupingBy(DataSample::getSource, Collectors.counting()));
    }

    public Optional<DataSample> maxFeatureCount(List<DataSample> samples) {
        return samples.stream()
                .max(Comparator.comparingInt(DataSample::getFeatureCount));
    }

    public List<DataSample> sortedByFeatureCountAndId(List<DataSample> samples) {
        return samples.stream()
                .sorted(Comparator.comparingInt(DataSample::getFeatureCount)
                        .thenComparing(DataSample::getId))
                .collect(Collectors.toList());
    }
}
