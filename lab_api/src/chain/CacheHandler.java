package chain;

public abstract class CacheHandler {
    protected CacheHandler nextHandler;

    public void setNextHandler(CacheHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract String handleRequest(String key);
}