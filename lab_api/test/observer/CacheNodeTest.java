package observer;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CacheNodeTest {

    @Test
    public void testPutAndGetLocal() {
        CacheNode node = new CacheNode("Node1");
        node.putLocal("K", "V");
        assertEquals(node.getLocal("K"), "V");
    }

    @Test
    public void testHandleInvalidationRemovesKey() {
        CacheNode node = new CacheNode("Node1");
        node.putLocal("K", "V");
        node.handleInvalidation("K");
        assertNull(node.getLocal("K"));
    }

    @Test
    public void testGetName() {
        CacheNode node = new CacheNode("ClusterNode-A");
        assertEquals(node.getNodeName(), "ClusterNode-A");
    }
}