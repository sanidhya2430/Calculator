package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringProcessorTest {

    StringProcessor processor = new StringProcessor();

    @Test
    void testConcatenate_ValidStrings() {
        String result = processor.concatenate("Hello", "World");
        assertEquals("HelloWorld", result);
    }

    @Test
    void testConcatenate_WithEmptyString() {
        String result = processor.concatenate("Hello", "");
        assertEquals("Hello", result);
    }

    @Test
    void testConcatenate_NullFirstArgument() {
        assertThrows(IllegalArgumentException.class, () ->
                processor.concatenate(null, "World")
        );
    }

    @Test
    void testConcatenate_NullSecondArgument() {
        assertThrows(IllegalArgumentException.class, () ->
                processor.concatenate("Hello", null)
        );
    }

    @Test
    void testIsPalindrome_True() {
        assertTrue(processor.isPalindrone("madam"));
    }

    @Test
    void testIsPalindrome_False() {
        assertFalse(processor.isPalindrone("hello"));
    }

    @Test
    void testIsPalindrome_Null() {
        assertFalse(processor.isPalindrone(null));
    }

    @Test
    void testIsPalindrome_SingleCharacter() {
        assertTrue(processor.isPalindrone("a"));
    }

    @Test
    void testIsPalindrome_EmptyString() {
        assertTrue(processor.isPalindrone(""));
    }
}