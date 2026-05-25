package decorator;

public interface CacheComponent {
    void put(String key, String value);
    String get(String key);
    int getMetricCount();
}