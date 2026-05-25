package strategy;

import java.util.Map;

public interface EvictionStrategy {
    String selectKeyToEvict(Map<String, Integer> frequencies, Map<String, Long> timestamps);
}