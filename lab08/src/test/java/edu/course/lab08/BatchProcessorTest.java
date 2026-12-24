package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class BatchProcessorTest {

    private final BatchProcessor<Integer, Integer> processor = new BatchProcessor<>();

    @Test
    void sequential_emptyInput_returnsEmptyList() {
        List<TaskResult<Integer>> results = processor.processSequentially(List.of(), x -> x * 2);
        assertTrue(results.isEmpty());
    }

    @Test
    void sequential_success() {
        List<TaskResult<Integer>> results = processor.processSequentially(
                List.of(1, 2, 3),
                x -> x * 10
        );

        assertEquals(3, results.size());
        for (int i = 0; i < 3; i++) {
            assertTrue(results.get(i).isSuccess());
            assertEquals(i, results.get(i).index());
            assertEquals((i + 1) * 10, results.get(i).value());
        }
    }

    @Test
    void sequential_oneFailureKeepsOthers() {
        List<TaskResult<Integer>> results = processor.processSequentially(
                List.of(1, 2, 3),
                x -> {
                    if (x == 2) throw new IllegalStateException("bad");
                    return x * 10;
                }
        );

        assertEquals(3, results.size());
        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertNotNull(results.get(1).error());
        assertTrue(results.get(2).isSuccess());
    }

    @Test
    void sequential_inputNotModified() {
        List<Integer> input = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> copy = new ArrayList<>(input);

        processor.processSequentially(input, x -> x * 2);

        assertEquals(copy, input);
    }

    @Test
    void concurrent_emptyInput() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(List.of(), x -> x * 2, executor);
            assertTrue(results.isEmpty());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void concurrent_success() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results =
                    processor.processConcurrently(List.of(1, 2, 3), x -> x * 10, executor);

            assertEquals(3, results.size());
            for (int i = 0; i < 3; i++) {
                assertTrue(results.get(i).isSuccess());
                assertEquals(i, results.get(i).index());
                assertEquals((i + 1) * 10, results.get(i).value());
            }
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void concurrent_orderPreservedEvenIfFirstIsSlow() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    List.of(1, 2, 3),
                    x -> {
                        if (x == 1) {
                            // первая задача искусственно спит дольше, чтобы проверить порядок
                            Thread.sleep(50);
                        }
                        return x * 10;
                    },
                    executor
            );

            assertEquals(3, results.size());
            assertEquals(0, results.get(0).index());
            assertEquals(1, results.get(1).index());
            assertEquals(2, results.get(2).index());
            assertEquals(10, results.get(0).value());
            assertEquals(20, results.get(1).value());
            assertEquals(30, results.get(2).value());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void concurrent_oneFailureKeepsOthers() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<Integer>> results = processor.processConcurrently(
                    List.of(1, 2, 3),
                    x -> {
                        if (x == 2) throw new IllegalStateException("bad");
                        return x * 10;
                    },
                    executor
            );

            assertEquals(3, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertNotNull(results.get(1).error());
            assertTrue(results.get(2).isSuccess());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    void concurrent_inputNotModified() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<Integer> input = new ArrayList<>(List.of(1, 2, 3));
            List<Integer> copy = new ArrayList<>(input);

            processor.processConcurrently(input, x -> x * 2, executor);

            assertEquals(copy, input);
        } finally {
            executor.shutdown();
        }
    }
}
