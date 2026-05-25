package decorator;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CompressionDecoratorTest {

    @Test
    public void testPutAndGetRestoresOriginalValue() {
        CompressionDecorator cache = new CompressionDecorator(new BaseCache());
        cache.put("key", "Hello, World!");
        assertEquals(cache.get("key"), "Hello, World!");
    }

    @Test
    public void testStoredValueIsDifferentFromOriginal() {
        BaseCache base = new BaseCache();
        CompressionDecorator cache = new CompressionDecorator(base);
        cache.put("key", "SomeValue");
        assertNotEquals(base.get("key"), "SomeValue");
    }

    @Test
    public void testGetNonExistentReturnsNull() {
        CompressionDecorator cache = new CompressionDecorator(new BaseCache());
        assertNull(cache.get("missing"));
    }

    @Test
    public void testDelegatesMetricCount() {
        MetricDecorator metric = new MetricDecorator(new BaseCache());
        CompressionDecorator cache = new CompressionDecorator(metric);
        cache.put("k", "v");
        cache.get("k");
        assertEquals(cache.getMetricCount(), 2);
    }
}
