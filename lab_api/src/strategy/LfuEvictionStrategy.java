package strategy;

import java.util.Map;

public class LfuEvictionStrategy implements EvictionStrategy {
    @Override
    public String selectKeyToEvict(Map<String, Integer> frequencies, Map<String, Long> timestamps) {
        String leastFrequentKey = null;
        int minFreq = Integer.MAX_VALUE;
        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            if (entry.getValue() < minFreq) {
                minFreq = entry.getValue();
                leastFrequentKey = entry.getKey();
            }
        }
        return leastFrequentKey;
    }
}