package decorator;

public class LoggingDecorator implements CacheComponent {
    private CacheComponent decoratedCache;
    private String lastLog = "";

    public LoggingDecorator(CacheComponent decoratedCache) {
        this.decoratedCache = decoratedCache;
    }

    @Override
    public void put(String key, String value) {
        lastLog = "Put key: " + key;
        decoratedCache.put(key, value);
    }

    @Override
    public String get(String key) {
        lastLog = "Get key: " + key;
        return decoratedCache.get(key);
    }

    public String getLastLog() {
        return lastLog;
    }

    @Override
    public int getMetricCount() {
        return decoratedCache.getMetricCount();
    }
}