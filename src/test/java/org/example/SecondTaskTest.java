package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SecondTaskTest {

    @Test
    void exampleFromTask() {
        // [a, c, e] и [b, c, f] → [a, b, e, f]
        List<String> list1 = List.of("a", "c", "e");
        List<String> list2 = List.of("b", "c", "f");

        List<String> result = SecondTask.findSymmetricDifference(list1, list2);

        // Проверяем размер
        assertEquals(4, result.size());

        // Проверяем, что все нужные элементы присутствуют
        assertTrue(result.contains("a"));
        assertTrue(result.contains("b"));
        assertTrue(result.contains("e"));
        assertTrue(result.contains("f"));
        assertFalse(result.contains("c"));
    }

    @Test
    void noCommonElements() {
        // Совсем нет общих — вернуть всё
        List<String> list1 = List.of("a", "b");
        List<String> list2 = List.of("c", "d");

        List<String> result = SecondTask.findSymmetricDifference(list1, list2);
        assertEquals(4, result.size());
    }

    @Test
    void allElementsCommon() {
        // Всё одинаково — вернуть пустой список
        List<String> list1 = List.of("a", "b", "c");
        List<String> list2 = List.of("a", "b", "c");

        List<String> result = SecondTask.findSymmetricDifference(list1, list2);
        assertTrue(result.isEmpty()); // Проверка, что список пустой
    }
}