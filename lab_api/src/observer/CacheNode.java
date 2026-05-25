package observer;

import java.util.HashMap;
import java.util.Map;

public class CacheNode implements CacheObserver {
    private String nodeName;
    private Map<String, String> localData = new HashMap<>();

    public CacheNode(String nodeName) {
        this.nodeName = nodeName;
    }

    public void putLocal(String key, String value) {
        localData.put(key, value);
    }

    public String getLocal(String key) {
        return localData.get(key);
    }

    @Override
    public void handleInvalidation(String key) {
        localData.remove(key);
    }

    public String getNodeName() {
        return nodeName;
    }
}