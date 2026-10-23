package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ThirdTaskTest {

    @Test
    void exampleFromTaskYes() {
        // a1 и a8 → да (одна вертикаль a)
        assertTrue(ThirdTask.isRookAttacking("a1", "a8"));
    }

    @Test
    void exampleFromTaskNo() {
        // a1 и c3 → нет (разные буквы и цифры)
        assertFalse(ThirdTask.isRookAttacking("a1", "c3"));
    }

    @Test
    void sameHorizontal() {
        // a1 и h1 → да (одна горизонталь 1)
        assertTrue(ThirdTask.isRookAttacking("a1", "h1"));
    }

    @Test
    void differentBoth() {
        // e2 и d4 → нет
        assertFalse(ThirdTask.isRookAttacking("e2", "d4"));
    }
}