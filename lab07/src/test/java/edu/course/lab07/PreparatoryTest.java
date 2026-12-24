package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class PreparatoryTest {

    @Test
    void streamTransformsListAndKeepsOriginal() {
        List<String> original = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(original);

        List<String> result = original.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted((a, b) -> {
                    int byLength = Integer.compare(a.length(), b.length());
                    return byLength != 0 ? byLength : a.compareTo(b);
                })
                .collect(Collectors.toList());

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, original);
    }
}