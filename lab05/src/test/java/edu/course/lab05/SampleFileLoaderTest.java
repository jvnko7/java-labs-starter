package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SampleFileLoaderTest {

    @TempDir
    Path tempDir;

    private Path writeFile(String... lines) throws IOException {
        Path file = tempDir.resolve("samples.csv");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void loadsValidFile() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128;READY",
                "S-102;dog;camera-2;64;READY"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(2, result.getSamples().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("S-101", result.getSamples().get(0).getId());
        assertEquals("cat", result.getSamples().get(0).getLabel());
        assertEquals(128, result.getSamples().get(0).getFeatureCount());
    }

    @Test
    void loadsUnicodeText() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-201;кошка;камера-1;128;READY"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(1, result.getSamples().size());
        assertEquals("кошка", result.getSamples().get(0).getLabel());
        assertEquals("камера-1", result.getSamples().get(0).getSource());
    }

    @Test
    void emptyFieldReportedAsError() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-101;;camera-1;128;READY"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(0, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("label", result.getErrors().get(0).getField());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void badNumberReportedAsError() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;abc;READY"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(0, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("featureCount", result.getErrors().get(0).getField());
    }

    @Test
    void unknownStatusReportedAsError() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128;UNKNOWN"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(0, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void wrongColumnCountReportedAsError() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(0, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
    }

    @Test
    void validAndInvalidLinesTogether() throws IOException {
        Path file = writeFile(
                "id;label;source;featureCount;status",
                "S-101;cat;camera-1;128;READY",
                "S-102;dog;camera-2;not-a-number;READY",
                "S-103;bird;camera-3;32;READY"
        );

        LoadResult result = new SampleFileLoader().load(file);

        assertEquals(2, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void missingFileThrowsDataLoadingException() {
        Path missing = tempDir.resolve("does-not-exist.csv");

        DataLoadingException ex = assertThrows(
                DataLoadingException.class,
                () -> new SampleFileLoader().load(missing)
        );

        assertNotNull(ex.getCause());
        assertTrue(ex.getCause() instanceof IOException);
    }
}
