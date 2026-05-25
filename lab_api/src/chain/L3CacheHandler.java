package chain;

import java.util.HashMap;
import java.util.Map;

public class L3CacheHandler extends CacheHandler {
    private Map<String, String> l3Storage = new HashMap<>();

    public void put(String key, String value) {
        l3Storage.put(key, value);
    }

    @Override
    public String handleRequest(String key) {
        if (l3Storage.containsKey(key)) {
            return "[L3 Hit] " + l3Storage.get(key);
        } else if (nextHandler != null) {
            return nextHandler.handleRequest(key);
        }
        return "[Miss] Key not found";
    }
}
