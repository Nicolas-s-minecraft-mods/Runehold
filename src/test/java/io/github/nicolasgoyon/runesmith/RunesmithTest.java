package io.github.nicolasgoyon.runesmith;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RunesmithTest {
    @Test
    void modIdIsRunesmith() {
        assertEquals("runesmith", Runesmith.MOD_ID);
    }
}
