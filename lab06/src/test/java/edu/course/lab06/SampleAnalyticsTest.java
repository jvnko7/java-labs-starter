package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class SampleAnalyticsTest {

    private final List<DataSample> samples = List.of(
            new DataSample("S-2", "cat", "camera-1", 128, "READY"),
            new DataSample("S-1", "dog", "camera-2", 64, "FAILED"),
            new DataSample("S-3", "bird", "camera-1", 128, "READY"),
            new DataSample("S-4", "fish", "camera-3", 32, "READY")
    );

    @Test
    void countByStatus() {
        SampleAnalytics analytics = new SampleAnalytics();
        Map<String, Integer> counts = analytics.countByStatus(samples);

        assertEquals(3, counts.get("READY"));
        assertEquals(1, counts.get("FAILED"));
        assertEquals(2, counts.size());
    }

    @Test
    void uniqueSources() {
        SampleAnalytics analytics = new SampleAnalytics();
        Set<String> sources = analytics.uniqueSources(samples);

        assertEquals(3, sources.size());
        assertTrue(sources.contains("camera-1"));
        assertTrue(sources.contains("camera-2"));
        assertTrue(sources.contains("camera-3"));
    }

    @Test
    void sortedByFeatureCountAndId() {
        SampleAnalytics analytics = new SampleAnalytics();
        List<DataSample> sorted = analytics.sortedByFeatureCountAndId(samples);

        assertEquals("S-4", sorted.get(0).getId()); // 32
        assertEquals("S-1", sorted.get(1).getId()); // 64
        assertEquals("S-2", sorted.get(2).getId()); // 128, id S-2
        assertEquals("S-3", sorted.get(3).getId()); // 128, id S-3
    }

    @Test
    void originalListNotModified() {
        List<DataSample> original = List.of(
                new DataSample("S-2", "cat", "camera-1", 128, "READY"),
                new DataSample("S-1", "dog", "camera-2", 64, "READY")
        );

        SampleAnalytics analytics = new SampleAnalytics();
        analytics.sortedByFeatureCountAndId(original);

        assertEquals("S-2", original.get(0).getId());
        assertEquals("S-1", original.get(1).getId());
    }
}
