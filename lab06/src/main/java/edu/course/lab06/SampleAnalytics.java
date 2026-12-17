package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SampleAnalytics {

    public Map<String, Integer> countByStatus(List<DataSample> samples) {
        Map<String, Integer> result = new HashMap<>();
        for (DataSample s : samples) {
            result.put(s.getStatus(), result.getOrDefault(s.getStatus(), 0) + 1);
        }
        return result;
    }

    public Set<String> uniqueSources(List<DataSample> samples) {
        Set<String> result = new HashSet<>();
        for (DataSample s : samples) {
            result.add(s.getSource());
        }
        return result;
    }

    public List<DataSample> sortedByFeatureCountAndId(List<DataSample> samples) {
        List<DataSample> copy = new ArrayList<>(samples);
        copy.sort(Comparator
                .comparingInt(DataSample::getFeatureCount)
                .thenComparing(DataSample::getId));
        return copy;
    }
}
