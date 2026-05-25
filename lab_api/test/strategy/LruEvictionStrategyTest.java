package strategy;

import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static org.testng.Assert.*;

public class LruEvictionStrategyTest {

    @Test
    public void testSelectOldestTimestamp() {
        EvictionStrategy strategy = new LruEvictionStrategy();
        Map<String, Long> timestamps = new HashMap<>();
        timestamps.put("A", 1500L);
        timestamps.put("B", 500L); // Самый старый (меньшее время)
        timestamps.put("C", 2000L);

        String evicted = strategy.selectKeyToEvict(new HashMap<>(), timestamps);
        assertEquals(evicted, "B");
    }

    @Test
    public void testSingleElement() {
        EvictionStrategy strategy = new LruEvictionStrategy();
        Map<String, Long> timestamps = new HashMap<>();
        timestamps.put("Single", 100L);

        assertEquals(strategy.selectKeyToEvict(new HashMap<>(), timestamps), "Single");
    }

    @Test
    public void testEmptyMapsReturnNull() {
        EvictionStrategy strategy = new LruEvictionStrategy();
        assertNull(strategy.selectKeyToEvict(new HashMap<>(), new HashMap<>()));
    }
}