package proxy;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class DatabaseProxyTest {

    @Test
    public void testFetchExistingValue() {
        DatabaseProxy proxy = new DatabaseProxy();
        assertEquals(proxy.fetchValue("ID1"), "DatabaseValue1");
    }

    @Test
    public void testFetchIncrementsHeavyQueryCount() {
        DatabaseProxy proxy = new DatabaseProxy();
        assertEquals(proxy.getHeavyQueryCount(), 0);
        proxy.fetchValue("ID1");
        assertEquals(proxy.getHeavyQueryCount(), 1);
    }

    @Test
    public void testFetchNonExistentReturnsNullAndDoesNotIncrement() {
        DatabaseProxy proxy = new DatabaseProxy();
        assertNull(proxy.fetchValue("ABSENT"));
        assertEquals(proxy.getHeavyQueryCount(), 0);
    }
}