package strategy;

import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static org.testng.Assert.*;

public class TtlStrategyTest {

    @Test
    public void testEvictsExpiredKey() {
        EvictionStrategy strategy = new TtlStrategy(1000);
        Map<String, Long> timestamps = new HashMap<>();
        long now = System.currentTimeMillis();
        timestamps.put("fresh", now);
        timestamps.put("expired", now - 5000L); // Просрочен на 5 секунд

        String evicted = strategy.selectKeyToEvict(new HashMap<>(), timestamps);
        assertEquals(evicted, "expired");
    }

    @Test
    public void testEvictsOldestWhenNoneExpired() {
        EvictionStrategy strategy = new TtlStrategy(100_000);
        Map<String, Long> timestamps = new HashMap<>();
        long now = System.currentTimeMillis();
        timestamps.put("newer", now - 1000L);
        timestamps.put("oldest", now - 9000L);

        String evicted = strategy.selectKeyToEvict(new HashMap<>(), timestamps);
        assertEquals(evicted, "oldest");
    }

    @Test
    public void testEmptyTimestampsReturnNull() {
        EvictionStrategy strategy = new TtlStrategy(1000);
        assertNull(strategy.selectKeyToEvict(new HashMap<>(), new HashMap<>()));
    }
}
