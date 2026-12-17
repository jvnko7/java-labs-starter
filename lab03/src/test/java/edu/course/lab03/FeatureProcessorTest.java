package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeatureProcessorTest {

    @Test
    void minMaxNormalizesToUnitRange() {
        double[] input = {10, 20, 30};
        double[] result = new FeatureProcessor(new MinMaxNormalization()).process(input);

        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 1e-9);
        assertArrayEquals(new double[]{10, 20, 30}, input, 1e-9);
    }

    @Test
    void minMaxHandlesEqualValues() {
        double[] result = new FeatureProcessor(new MinMaxNormalization())
                .process(new double[]{5, 5, 5});

        assertArrayEquals(new double[]{0.0, 0.0, 0.0}, result, 1e-9);
    }

    @Test
    void meanCenteringSubtractsMean() {
        double[] input = {2, 4, 6};
        double[] result = new FeatureProcessor(new MeanCenteringNormalization()).process(input);

        assertArrayEquals(new double[]{-2.0, 0.0, 2.0}, result, 1e-9);
        assertArrayEquals(new double[]{2, 4, 6}, input, 1e-9);
    }

    @Test
    void meanCenteringHandlesEmptyArray() {
        double[] result = new FeatureProcessor(new MeanCenteringNormalization())
                .process(new double[0]);

        assertEquals(0, result.length);
    }

    @Test
    void strategyIsReplaceable() {
        double[] input = {1, 2, 3};

        FeatureProcessor processor = new FeatureProcessor(new MinMaxNormalization());
        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, processor.process(input), 1e-9);

        processor = new FeatureProcessor(new MeanCenteringNormalization());
        assertArrayEquals(new double[]{-1.0, 0.0, 1.0}, processor.process(input), 1e-9);
    }
}
