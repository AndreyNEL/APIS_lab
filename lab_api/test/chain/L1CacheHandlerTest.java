package chain;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class L1CacheHandlerTest {

    @Test
    public void testL1Hit() {
        L1CacheHandler l1 = new L1CacheHandler();
        l1.put("key", "val");
        String result = l1.handleRequest("key");
        assertEquals(result, "[L1 Hit] val");
    }

    @Test
    public void testL1MissPassesToNext() {
        L1CacheHandler l1 = new L1CacheHandler();
        L2CacheHandler l2 = new L2CacheHandler();
        l2.put("key2", "val2");
        l1.setNextHandler(l2);

        String result = l1.handleRequest("key2");
        assertEquals(result, "[L2 Hit] val2");
    }

    @Test
    public void testL1SavesDataOnReturnPath() {
        L1CacheHandler l1 = new L1CacheHandler();
        L2CacheHandler l2 = new L2CacheHandler();
        l2.put("sharedKey", "sharedVal");
        l1.setNextHandler(l2);

        l1.handleRequest("sharedKey"); // Промах в L1, попадание в L2, кэширование в L1

        // Теперь это должно быть попаданием именно в L1
        assertEquals(l1.handleRequest("sharedKey"), "[L1 Hit] sharedVal");
    }
}