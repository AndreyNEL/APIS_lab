package chain;

import proxy.DatabaseProxy;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class DatabaseHandlerTest {

    @Test
    public void testDatabaseHit() {
        DatabaseHandler dbHandler = new DatabaseHandler(new DatabaseProxy());
        assertEquals(dbHandler.handleRequest("ID1"), "[DB Hit] DatabaseValue1");
    }

    @Test
    public void testDatabaseMiss() {
        DatabaseHandler dbHandler = new DatabaseHandler(new DatabaseProxy());
        assertEquals(dbHandler.handleRequest("UNKNOWN"), "[Miss] Key not found in DB");
    }

    @Test
    public void testDatabaseHandlerNoNextRequired() {
        DatabaseHandler dbHandler = new DatabaseHandler(new DatabaseProxy());
        dbHandler.setNextHandler(null); // Базовый конечный обработчик
        assertNotNull(dbHandler.handleRequest("ID1"));
    }
}