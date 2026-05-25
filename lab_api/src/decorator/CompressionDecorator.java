package decorator;

import java.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class CompressionDecorator implements CacheComponent {
    private CacheComponent decoratedCache;

    public CompressionDecorator(CacheComponent decoratedCache) {
        this.decoratedCache = decoratedCache;
    }

    @Override
    public void put(String key, String value) {
        decoratedCache.put(key, compress(value));
    }

    @Override
    public String get(String key) {
        String stored = decoratedCache.get(key);
        if (stored == null) {
            return null;
        }
        return decompress(stored);
    }

    @Override
    public int getMetricCount() {
        return decoratedCache.getMetricCount();
    }

    private String compress(String value) {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             GZIPOutputStream gzip = new GZIPOutputStream(bos)) {
            gzip.write(value.getBytes(StandardCharsets.UTF_8));
            gzip.finish();
            return Base64.getEncoder().encodeToString(bos.toByteArray());
        } catch (IOException e) {
            return value;
        }
    }

    private String decompress(String compressed) {
        try {
            byte[] decoded = Base64.getDecoder().decode(compressed);
            try (GZIPInputStream gzip = new GZIPInputStream(new ByteArrayInputStream(decoded));
                 ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
                byte[] buffer = new byte[256];
                int len;
                while ((len = gzip.read(buffer)) != -1) {
                    bos.write(buffer, 0, len);
                }
                return bos.toString(StandardCharsets.UTF_8.name());
            }
        } catch (IOException e) {
            return compressed;
        }
    }
}
