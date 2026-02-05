package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import backend.Name;

class NameTest {

    @Test
    void testShortName() {
        Name name = new Name("Alice", "Smith");
        assertEquals("AS", name.getShortName());

        Name name2 = new Name("", "Smith");
        assertEquals("S", name2.getShortName());

        Name name3 = new Name("Alice", "");
        assertEquals("A", name3.getShortName());

        Name name4 = new Name("", "");
        assertEquals("--", name4.getShortName());
    }

    @Test
    void testFullName() {
        Name name = new Name("Alice", "Smith");
        assertEquals("Alice Smith", name.getFullName());
    }
}
