package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FirstTaskTest {

    @Test
    void exampleFromTask() {
        // [1, 3, 5] и [2, 3, 5] → 2
        int[] list1 = {1, 3, 5};
        int[] list2 = {2, 3, 5};
        assertEquals(2, FirstTask.countCommonElements(list1, list2));
    }

    @Test
    void noCommonElements() {
        assertEquals(0, FirstTask.countCommonElements(new int[]{1, 2}, new int[]{3, 4}));
    }

    @Test
    void allElementsCommon() {
        assertEquals(3, FirstTask.countCommonElements(new int[]{1, 2, 3}, new int[]{1, 2, 3}));
    }
}