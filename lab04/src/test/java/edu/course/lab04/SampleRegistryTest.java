package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class SampleRegistryTest {

    @Test
    void equalKeysFindSameValue() {
        SampleRegistry reg = new SampleRegistry();
        reg.put(new SampleId("iris", 1), new DataSample("s1", new double[]{1, 2}));

        DataSample found = reg.get(new SampleId("iris", 1));
        assertNotNull(found);
        assertEquals("s1", found.getId());
    }

    @Test
    void repeatedPutReplacesAndDoesNotIncreaseSize() {
        SampleRegistry reg = new SampleRegistry();
        reg.put(new SampleId("iris", 1), new DataSample("s1", new double[]{1, 2}));
        reg.put(new SampleId("iris", 1), new DataSample("s2", new double[]{3, 4}));

        assertEquals(1, reg.size());
        assertEquals("s2", reg.get(new SampleId("iris", 1)).getId());
    }

    @Test
    void collidingKeysKeepDifferentValues() {
        Map<CollidingSampleId, String> map = new HashMap<>();
        CollidingSampleId k1 = new CollidingSampleId("iris", 1);
        CollidingSampleId k2 = new CollidingSampleId("iris", 2);

        assertEquals(k1.hashCode(), k2.hashCode()); // одинаковый хеш
        map.put(k1, "v1");
        map.put(k2, "v2");

        assertEquals(2, map.size());
        assertEquals("v1", map.get(k1));
        assertEquals("v2", map.get(k2));
    }

    @Test
    void equalsReturnsFalseForNullAndOtherType() {
        SampleId id = new SampleId("iris", 1);

        assertNotEquals(id, null);
        assertNotEquals(id, "iris:1");
    }

    @Test
    void registryOperations() {
        SampleRegistry reg = new SampleRegistry();
        SampleId k = new SampleId("iris", 5);
        DataSample v = new DataSample("s5", new double[]{1});

        reg.put(k, v);
        assertTrue(reg.containsKey(k));
        assertEquals(1, reg.size());

        assertEquals("s5", reg.remove(k).getId());
        assertFalse(reg.containsKey(k));
        assertEquals(0, reg.size());
    }

    @Test
    void mutableKeyBreaksLookup() {
        Map<MutableSampleId, String> map = new HashMap<>();
        MutableSampleId key = new MutableSampleId("iris", 1);
        map.put(key, "value");

        assertEquals("value", map.get(key));

        // Меняем поле, участвующее в equals/hashCode
        key.setObservationNumber(2);

        // Теперь поиск по тому же объекту не находит значение
        assertNull(map.get(key));
    }
}