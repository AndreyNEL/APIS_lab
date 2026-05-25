package chain;

import proxy.DatabaseProxy;

public class DatabaseHandler extends CacheHandler {
    private DatabaseProxy dbProxy;

    public DatabaseHandler(DatabaseProxy dbProxy) {
        this.dbProxy = dbProxy;
    }

    @Override
    public String handleRequest(String key) {
        String dbValue = dbProxy.fetchValue(key);
        if (dbValue != null) {
            return "[DB Hit] " + dbValue;
        }
        return "[Miss] Key not found in DB";
    }
}