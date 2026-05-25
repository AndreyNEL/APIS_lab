package observer;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class InvalidationNotifierTest {

    @Test
    public void testNotifySingleObserver() {
        InvalidationNotifier notifier = new InvalidationNotifier();
        CacheNode node = new CacheNode("N1");
        node.putLocal("key", "val");
        notifier.registerObserver(node);

        notifier.notifyInvalidation("key");
        assertNull(node.getLocal("key"));
    }

    @Test
    public void testNotifyMultipleObservers() {
        InvalidationNotifier notifier = new InvalidationNotifier();
        CacheNode node1 = new CacheNode("N1");
        CacheNode node2 = new CacheNode("N2");
        node1.putLocal("key", "val");
        node2.putLocal("key", "val");

        notifier.registerObserver(node1);
        notifier.registerObserver(node2);

        notifier.notifyInvalidation("key");
        assertNull(node1.getLocal("key"));
        assertNull(node2.getLocal("key"));
    }

    @Test
    public void testNotifyWithNoObserversDoesNotCrash() {
        InvalidationNotifier notifier = new InvalidationNotifier();
        notifier.notifyInvalidation("anyKey"); // Не должно выбрасывать исключений
    }
}