package strategy;

import java.util.Map;

public class LruEvictionStrategy implements EvictionStrategy {
    @Override
    public String selectKeyToEvict(Map<String, Integer> frequencies, Map<String, Long> timestamps) {
        String oldestKey = null;
        long minTime = Long.MAX_VALUE;
        for (Map.Entry<String, Long> entry : timestamps.entrySet()) {
            if (entry.getValue() < minTime) {
                minTime = entry.getValue();
                oldestKey = entry.getKey();
            }
        }
        return oldestKey;
    }
}