package proxy;

import java.util.HashMap;
import java.util.Map;

public class DatabaseProxy {
    private Map<String, String> remoteDatabaseMock;
    private int heavyQueryCount = 0;

    public DatabaseProxy() {
        remoteDatabaseMock = new HashMap<>();
        remoteDatabaseMock.put("ID1", "DatabaseValue1");
        remoteDatabaseMock.put("ID2", "DatabaseValue2");
    }

    public String fetchValue(String key) {
        if (remoteDatabaseMock.containsKey(key)) {
            heavyQueryCount++; // имитация ресурсоемкой операции
            return remoteDatabaseMock.get(key);
        }
        return null;
    }

    public int getHeavyQueryCount() {
        return heavyQueryCount;
    }
}