package decorator;

import java.util.HashMap;
import java.util.Map;

public class BaseCache implements CacheComponent {
    private Map<String, String> storage = new HashMap<>();

    @Override
    public void put(String key, String value) {
        storage.put(key, value);
    }

    @Override
    public String get(String key) {
        return storage.get(key);
    }

    @Override
    public int getMetricCount() {
        return 0;
    }
}