package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class SampleRegistry {
    private final Map<SampleId, DataSample> map = new HashMap<>();

    public void put(SampleId key, DataSample value) {
        map.put(key, value);
    }

    public DataSample get(SampleId key) {
        return map.get(key);
    }

    public DataSample remove(SampleId key) {
        return map.remove(key);
    }

    public boolean containsKey(SampleId key) {
        return map.containsKey(key);
    }

    public int size() {
        return map.size();
    }
}
