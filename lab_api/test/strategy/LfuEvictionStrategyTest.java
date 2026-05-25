package strategy;

import org.testng.annotations.Test;
import java.util.HashMap;
import java.util.Map;
import static org.testng.Assert.*;

public class LfuEvictionStrategyTest {

    @Test
    public void testSelectLeastFrequent() {
        EvictionStrategy strategy = new LfuEvictionStrategy();
        Map<String, Integer> frequencies = new HashMap<>();
        frequencies.put("A", 10);
        frequencies.put("B", 2); // Наименьшая частота
        frequencies.put("C", 5);

        String evicted = strategy.selectKeyToEvict(frequencies, new HashMap<>());
        assertEquals(evicted, "B");
    }

    @Test
    public void testTieBreakingTakesFirst() {
        EvictionStrategy strategy = new LfuEvictionStrategy();
        Map<String, Integer> frequencies = new HashMap<>();
        frequencies.put("A", 3);
        frequencies.put("B", 3);

        String evicted = strategy.selectKeyToEvict(frequencies, new HashMap<>());
        assertTrue(evicted.equals("A") || evicted.equals("B"));
    }

    @Test
    public void testEmptyFrequenciesReturnNull() {
        EvictionStrategy strategy = new LfuEvictionStrategy();
        assertNull(strategy.selectKeyToEvict(new HashMap<>(), new HashMap<>()));
    }
}