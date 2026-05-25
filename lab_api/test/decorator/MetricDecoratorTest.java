package decorator;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class MetricDecoratorTest {

    @Test
    public void testPutIncrementsMetrics() {
        MetricDecorator cache = new MetricDecorator(new BaseCache());
        cache.put("k", "v");
        assertEquals(cache.getMetricCount(), 1);
    }

    @Test
    public void testGetIncrementsMetrics() {
        MetricDecorator cache = new MetricDecorator(new BaseCache());
        cache.get("k");
        assertEquals(cache.getMetricCount(), 1);
    }

    @Test
    public void testMultipleOperationsAccumulate() {
        MetricDecorator cache = new MetricDecorator(new BaseCache());
        cache.put("k1", "v1");
        cache.put("k2", "v2");
        cache.get("k1");
        assertEquals(cache.getMetricCount(), 3);
    }
}