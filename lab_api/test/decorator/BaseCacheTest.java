package decorator;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class BaseCacheTest {

    @Test
    public void testPutAndGet() {
        BaseCache cache = new BaseCache();
        cache.put("key", "value");
        assertEquals(cache.get("key"), "value");
    }

    @Test
    public void testGetNonExistentReturnsNull() {
        BaseCache cache = new BaseCache();
        assertNull(cache.get("missing"));
    }

    @Test
    public void testMetricCountIsAlwaysZero() {
        BaseCache cache = new BaseCache();
        cache.put("k", "v");
        cache.get("k");
        assertEquals(cache.getMetricCount(), 0);
    }
}