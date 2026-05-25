package chain;

import proxy.DatabaseProxy;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class L3CacheHandlerTest {

    @Test
    public void testL3Hit() {
        L3CacheHandler l3 = new L3CacheHandler();
        l3.put("key", "val");
        assertEquals(l3.handleRequest("key"), "[L3 Hit] val");
    }

    @Test
    public void testL3MissPassesToNext() {
        L3CacheHandler l3 = new L3CacheHandler();
        DatabaseHandler db = new DatabaseHandler(new DatabaseProxy());
        l3.setNextHandler(db);

        String result = l3.handleRequest("ID1");
        assertEquals(result, "[DB Hit] DatabaseValue1");
    }

    @Test
    public void testL3MissWithoutNextReturnsMissString() {
        L3CacheHandler l3 = new L3CacheHandler();
        assertEquals(l3.handleRequest("absent"), "[Miss] Key not found");
    }

    @Test
    public void testFullChainL1L2L3DB() {
        L1CacheHandler l1 = new L1CacheHandler();
        L2CacheHandler l2 = new L2CacheHandler();
        L3CacheHandler l3 = new L3CacheHandler();
        DatabaseHandler db = new DatabaseHandler(new DatabaseProxy());

        l1.setNextHandler(l2);
        l2.setNextHandler(l3);
        l3.setNextHandler(db);

        l3.put("L3_Key", "L3_Value");

        String result = l1.handleRequest("L3_Key");
        assertEquals(result, "[L3 Hit] L3_Value");
    }
}
