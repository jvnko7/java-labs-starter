package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    @Test
    void sameIsbnFoundByDifferentInstance() {
        Book b1 = new Book("978-3-16-148410-0", "Clean Code");
        Book b2 = new Book("978-3-16-148410-0", "Another Title");

        Map<Book, String> map = new HashMap<>();
        map.put(b1, "shelf A");

        assertEquals("shelf A", map.get(b2));
    }

    @Test
    void differentIsbnNotEqual() {
        Book b1 = new Book("111", "One");
        Book b2 = new Book("222", "Two");

        assertNotEquals(b1, b2);
    }
}
