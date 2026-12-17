package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class SampleFileLoader {

    private static final String HEADER = "id;label;source;featureCount;status";
    private static final int EXPECTED_FIELDS = 5;

    public LoadResult load(Path path) {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Cannot read " + path, e);
        }

        List<DataSample> samples = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        if (lines.isEmpty()) {
            errors.add(new ValidationError(1, "header", "Файл пуст"));
            return new LoadResult(samples, errors);
        }

        if (!HEADER.equals(lines.get(0))) {
            errors.add(new ValidationError(1, "header", "Неверный заголовок: " + lines.get(0)));
            return new LoadResult(samples, errors);
        }

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue;

            int lineNumber = i + 1;
            String[] parts = line.split(";", -1);

            if (parts.length != EXPECTED_FIELDS) {
                errors.add(new ValidationError(lineNumber, "line", "Ожидалось " + EXPECTED_FIELDS + " полей, получено " + parts.length));
                continue;
            }

            String id = parts[0].trim();
            String label = parts[1].trim();
            String source = parts[2].trim();
            String featureCountStr = parts[3].trim();
            String status = parts[4].trim();

            if (id.isEmpty()) {
                errors.add(new ValidationError(lineNumber, "id", "Пустое поле id"));
                continue;
            }
            if (label.isEmpty()) {
                errors.add(new ValidationError(lineNumber, "label", "Пустое поле label"));
                continue;
            }
            if (source.isEmpty()) {
                errors.add(new ValidationError(lineNumber, "source", "Пустое поле source"));
                continue;
            }

            int featureCount;
            try {
                featureCount = Integer.parseInt(featureCountStr);
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(lineNumber, "featureCount", "Неверное число: " + featureCountStr));
                continue;
            }
            if (featureCount <= 0) {
                errors.add(new ValidationError(lineNumber, "featureCount", "Число признаков должно быть > 0"));
                continue;
            }

            if (!"READY".equals(status) && !"FAILED".equals(status)) {
                errors.add(new ValidationError(lineNumber, "status", "Неизвестный статус: " + status));
                continue;
            }

            samples.add(new DataSample(id, label, source, featureCount, status));
        }

        return new LoadResult(samples, errors);
    }
}