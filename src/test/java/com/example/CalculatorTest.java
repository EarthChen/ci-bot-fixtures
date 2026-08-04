package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    @Test
    void addReturnsSum() {
        // BUG: asserts 4, but add(2,3) == 5. Class 1 (test bug).
        assertEquals(4, new Calculator().add(2, 3));
    }
}
