package observer;

public interface CacheObserver {
    void handleInvalidation(String key);
}