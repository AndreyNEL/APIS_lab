package observer;

import java.util.ArrayList;
import java.util.List;

public class InvalidationNotifier {
    private List<CacheObserver> observers = new ArrayList<>();

    public void registerObserver(CacheObserver observer) {
        observers.add(observer);
    }

    public void notifyInvalidation(String key) {
        for (CacheObserver observer : observers) {
            observer.handleInvalidation(key);
        }
    }
}