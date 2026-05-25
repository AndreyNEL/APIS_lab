package entity;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CacheEntryTest {

    @Test
    public void testGetters() {
        CacheEntry entry = new CacheEntry("myKey", "myValue");
        assertEquals(entry.getKey(), "myKey");
        assertEquals(entry.getValue(), "myValue");
    }

    @Test
    public void testEqualsAndHashCode() {
        CacheEntry entry1 = new CacheEntry("key", "value");
        CacheEntry entry2 = new CacheEntry("key", "value");
        CacheEntry entry3 = new CacheEntry("different", "value");

        assertEquals(entry1, entry2);
        assertNotEquals(entry1, entry3);
        assertEquals(entry1.hashCode(), entry2.hashCode());
    }

    @Test
    public void testToStringFormat() {
        CacheEntry entry = new CacheEntry("testKey", "testValue");
        String expected = "CacheEntry{key='testKey', value='testValue'}";
        assertEquals(entry.toString(), expected);
    }
}