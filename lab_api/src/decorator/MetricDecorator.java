package decorator;

public class MetricDecorator implements CacheComponent {
    private CacheComponent decoratedCache;
    private int operationCount = 0;

    public MetricDecorator(CacheComponent decoratedCache) {
        this.decoratedCache = decoratedCache;
    }

    @Override
    public void put(String key, String value) {
        operationCount++;
        decoratedCache.put(key, value);
    }

    @Override
    public String get(String key) {
        operationCount++;
        return decoratedCache.get(key);
    }

    @Override
    public int getMetricCount() {
        return operationCount;
    }
}