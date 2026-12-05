import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {

    private StringManipulator sm;

    @BeforeEach
    void setUp() {
        sm = new StringManipulator();
    }

    @Test
    void testConcatenate() {
        assertEquals("HelloWorld", sm.concatenate("Hello", "World"));
        assertEquals("Hello", sm.concatenate("Hello", ""));
        assertEquals("", sm.concatenate("", ""));
    }

    @Test
    void testFindLength() {
        assertEquals(5, sm.findLength("Hello"));
        assertEquals(0, sm.findLength(""));
        assertEquals(11, sm.findLength("Hello World"));
    }

    @Test
    void testConvertToUpperCase() {
        assertEquals("HELLO", sm.convertToUpperCase("hello"));
        assertEquals("HELLO WORLD", sm.convertToUpperCase("Hello World"));
        assertEquals("ABC123", sm.convertToUpperCase("abc123"));
    }

    @Test
    void testConvertToLowerCase() {
        assertEquals("hello", sm.convertToLowerCase("HELLO"));
        assertEquals("hello world", sm.convertToLowerCase("Hello World"));
        assertEquals("abc123", sm.convertToLowerCase("ABC123"));
    }

    @Test
    void testContainsSubstring() {
        assertTrue(sm.containsSubstring("Hello World", "World"));
        assertTrue(sm.containsSubstring("Hello World", "lo W"));
        assertFalse(sm.containsSubstring("Hello World", "world"));
        assertFalse(sm.containsSubstring("Hello", "Bye"));
        assertTrue(sm.containsSubstring("Hello", ""));
    }
}