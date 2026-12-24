package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoxTest {

    @Test
    void boxOfString() {
        Box<String> box = new Box<>("hello");
        assertEquals("hello", box.get());
        box.set("world");
        assertEquals("world", box.get());
    }

    @Test
    void boxOfInteger() {
        Box<Integer> box = new Box<>(42);
        assertEquals(42, box.get());
        box.set(100);
        assertEquals(100, box.get());
    }

    // Некомпилируемая строка (пример ошибки, которую предотвращает параметр типа):
    // Box<String> bad = new Box<>("a"); bad.set(123);
}
