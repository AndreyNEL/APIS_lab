package strategy;

import java.util.Map;

public class TtlStrategy implements EvictionStrategy {
    private long ttlMillis;

    public TtlStrategy(long ttlMillis) {
        this.ttlMillis = ttlMillis;
    }

    @Override
    public String selectKeyToEvict(Map<String, Integer> frequencies, Map<String, Long> timestamps) {
        long now = System.currentTimeMillis();
        String expiredKey = null;
        long oldestTimestamp = Long.MAX_VALUE;

        for (Map.Entry<String, Long> entry : timestamps.entrySet()) {
            long age = now - entry.getValue();
            if (age >= ttlMillis) {
                if (entry.getValue() < oldestTimestamp) {
                    oldestTimestamp = entry.getValue();
                    expiredKey = entry.getKey();
                }
            }
        }

        // Если просроченных нет — вытесняем самый старый
        if (expiredKey == null) {
            for (Map.Entry<String, Long> entry : timestamps.entrySet()) {
                if (entry.getValue() < oldestTimestamp) {
                    oldestTimestamp = entry.getValue();
                    expiredKey = entry.getKey();
                }
            }
        }

        return expiredKey;
    }
}
