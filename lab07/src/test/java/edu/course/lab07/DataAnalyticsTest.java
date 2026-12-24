package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    private DataSample sample(String id, String label, String source, int fc, String status) {
        return new DataSample(id, label, source, fc, status);
    }

    @Test
    void emptyListFilterReturnsEmpty() {
        assertTrue(analytics.filterByStatus(List.of(), "READY").isEmpty());
    }

    @Test
    void singleElementFilter() {
        List<DataSample> list = List.of(sample("S-1", "cat", "cam-1", 10, "READY"));
        assertEquals(1, analytics.filterByStatus(list, "READY").size());
        assertEquals(0, analytics.filterByStatus(list, "FAILED").size());
    }

    @Test
    void multipleStatusesFilter() {
        List<DataSample> list = List.of(
                sample("S-1", "cat", "cam-1", 10, "READY"),
                sample("S-2", "dog", "cam-2", 20, "FAILED"),
                sample("S-3", "bird", "cam-1", 30, "READY")
        );
        List<DataSample> ready = analytics.filterByStatus(list, "READY");
        assertEquals(2, ready.size());
        assertEquals("S-1", ready.get(0).getId());
        assertEquals("S-3", ready.get(1).getId());
    }

    @Test
    void sortedNormalizedLabelsWithEqualLengths() {
        List<DataSample> list = List.of(
                sample("S-1", " beta ", "cam-1", 10, "READY"),
                sample("S-2", "alpha", "cam-2", 20, "READY"),
                sample("S-3", "gamma", "cam-3", 30, "READY")
        );
        List<String> labels = analytics.sortedNormalizedLabels(list);
        assertEquals(List.of("BETA", "ALPHA", "GAMMA"), labels);
    }

    @Test
    void countBySourceReturnsGroups() {
        List<DataSample> list = List.of(
                sample("S-1", "cat", "cam-1", 10, "READY"),
                sample("S-2", "dog", "cam-2", 20, "READY"),
                sample("S-3", "bird", "cam-1", 30, "FAILED")
        );
        Map<String, Long> counts = analytics.countBySource(list);
        assertEquals(2L, counts.get("cam-1"));
        assertEquals(1L, counts.get("cam-2"));
        assertEquals(2, counts.size());
    }

    @Test
    void maxFeatureCountOnEmptyReturnsEmptyOptional() {
        Optional<DataSample> max = analytics.maxFeatureCount(List.of());
        assertTrue(max.isEmpty());
    }

    @Test
    void maxFeatureCountOnNonEmptyReturnsMax() {
        List<DataSample> list = List.of(
                sample("S-1", "cat", "cam-1", 10, "READY"),
                sample("S-2", "dog", "cam-2", 50, "READY"),
                sample("S-3", "bird", "cam-3", 20, "READY")
        );
        Optional<DataSample> max = analytics.maxFeatureCount(list);
        assertTrue(max.isPresent());
        assertEquals("S-2", max.get().getId());
    }

    @Test
    void sortedByFeatureCountAndIdWithEqualFeatureCounts() {
        List<DataSample> list = List.of(
                sample("S-2", "cat", "cam-1", 128, "READY"),
                sample("S-1", "dog", "cam-2", 128, "READY"),
                sample("S-3", "bird", "cam-3", 64, "READY")
        );
        List<DataSample> sorted = analytics.sortedByFeatureCountAndId(list);
        assertEquals("S-3", sorted.get(0).getId());
        assertEquals("S-1", sorted.get(1).getId());
        assertEquals("S-2", sorted.get(2).getId());
    }

    @Test
    void inputListIsNotModified() {
        DataSample a = sample("S-1", "cat", "cam-1", 10, "READY");
        DataSample b = sample("S-2", "dog", "cam-2", 20, "FAILED");
        List<DataSample> original = List.of(a, b);

        analytics.filterByStatus(original, "READY");
        analytics.sortedNormalizedLabels(original);
        analytics.countBySource(original);
        analytics.maxFeatureCount(original);
        analytics.sortedByFeatureCountAndId(original);

        assertEquals(2, original.size());
        assertEquals("S-1", original.get(0).getId());
        assertEquals("S-2", original.get(1).getId());
    }
}
