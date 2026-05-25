package chain;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class L2CacheHandlerTest {

    @Test
    public void testL2Hit() {
        L2CacheHandler l2 = new L2CacheHandler();
        l2.put("key", "val");
        assertEquals(l2.handleRequest("key"), "[L2 Hit] val");
    }

    @Test
    public void testL2MissPassesToNext() {
        L2CacheHandler l2 = new L2CacheHandler();
        l2.setNextHandler(new CacheHandler() {
            @Override
            public String handleRequest(String key) {
                return "Passed";
            }
        });
        assertEquals(l2.handleRequest("missing"), "Passed");
    }

    @Test
    public void testL2MissWithoutNextReturnsMissString() {
        L2CacheHandler l2 = new L2CacheHandler();
        assertEquals(l2.handleRequest("any"), "[Miss] Key not found");
    }
}