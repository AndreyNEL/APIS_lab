package chain;

import java.util.HashMap;
import java.util.Map;

public class L1CacheHandler extends CacheHandler {
    private Map<String, String> l1Storage = new HashMap<>();

    public void put(String key, String value) {
        l1Storage.put(key, value);
    }

    @Override
    public String handleRequest(String key) {
        if (l1Storage.containsKey(key)) {
            return "[L1 Hit] " + l1Storage.get(key);
        } else if (nextHandler != null) {
            String val = nextHandler.handleRequest(key);
            if (val != null && !val.contains("Miss")) {
                // Продвигаем данные в L1 на обратном пути конвейера
                l1Storage.put(key, val.substring(val.indexOf("]") + 2));
            }
            return val;
        }
        return "[Miss] Key not found";
    }
}