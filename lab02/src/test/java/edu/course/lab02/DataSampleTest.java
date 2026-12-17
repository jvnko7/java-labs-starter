package edu.course.lab02;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DataSampleTest {
    @Test
    void testCreateValidSample() {
        DataSample sample = new DataSample("S1", "cat", new double[]{1.0, 2.0, 3.0});
        assertEquals("S1", sample.getId());
        assertEquals(SampleStatus.NEW, sample.getStatus());
        assertFalse(sample.isReady());
    }

    @Test
    void testChangeStatus() {
        DataSample sample = new DataSample("S2", "dog", new double[]{1.0});
        sample.changeStatus(SampleStatus.READY);
        assertTrue(sample.isReady());
    }

    @Test
    void testAverageCalculation() {
        DataSample sample = new DataSample("S3", "bird", new double[]{2.0, 4.0, 6.0});
        assertEquals(4.0, sample.getAverageFeatureValue(), 0.0001);
    }

    @Test
    void testFeaturesAreCopiedInConstructor() {
        double[] original = {1.0, 2.0};
        DataSample sample = new DataSample("S4", "fish", original);
        original[0] = 99.0;
        assertEquals(1.0, sample.getFeatures()[0]);
    }

    @Test
    void testInvalidParametersThrow() {
        assertThrows(IllegalArgumentException.class, () -> new DataSample("", "test", new double[]{1.0}));
        assertThrows(IllegalArgumentException.class, () -> new DataSample("S5", "test", new double[]{}));
    }
}