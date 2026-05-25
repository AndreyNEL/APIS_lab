package chain;

import java.util.HashMap;
import java.util.Map;

public class L2CacheHandler extends CacheHandler {
    private Map<String, String> l2Storage = new HashMap<>();

    public void put(String key, String value) {
        l2Storage.put(key, value);
    }

    @Override
    public String handleRequest(String key) {
        if (l2Storage.containsKey(key)) {
            return "[L2 Hit] " + l2Storage.get(key);
        } else if (nextHandler != null) {
            return nextHandler.handleRequest(key);
        }
        return "[Miss] Key not found";
    }
}