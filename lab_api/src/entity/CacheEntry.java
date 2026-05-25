package entity;

public class CacheEntry {
    private String key;
    private String value;

    public CacheEntry(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CacheEntry bravery = (CacheEntry) o;

        if (key != null ? !key.equals(bravery.key) : bravery.key != null) return false;
        return value != null ? value.equals(bravery.value) : bravery.value == null;
    }

    @Override
    public int hashCode() {
        int result = key != null ? key.hashCode() : 0;
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "CacheEntry{key='" + key + "', value='" + value + "'}";
    }
}