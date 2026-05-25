package decorator;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class LoggingDecoratorTest {

    @Test
    public void testLogAfterPut() {
        LoggingDecorator cache = new LoggingDecorator(new BaseCache());
        cache.put("myKey", "val");
        assertEquals(cache.getLastLog(), "Put key: myKey");
    }

    @Test
    public void testLogAfterGet() {
        LoggingDecorator cache = new LoggingDecorator(new BaseCache());
        cache.get("anotherKey");
        assertEquals(cache.getLastLog(), "Get key: anotherKey");
    }

    @Test
    public void testDelegatesMetricCount() {
        MetricDecorator metric = new MetricDecorator(new BaseCache());
        LoggingDecorator cache = new LoggingDecorator(metric);
        cache.put("k", "v");
        assertEquals(cache.getMetricCount(), 1);
    }
}