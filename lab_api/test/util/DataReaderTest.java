package util;

import entity.CacheEntry;
import org.testng.annotations.Test;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.testng.Assert.*;

public class DataReaderTest {

    @Test
    public void testReadValidEntries() throws IOException {
        Path tempFile = Files.createTempFile("valid_entries", ".txt");
        try (BufferedWriter writer = Files.newBufferedWriter(tempFile)) {
            writer.write("K1,V1\nK2,V2");
        }

        DataReader reader = new DataReader();
        List<CacheEntry> result = reader.readCacheEntries(tempFile.toString());

        assertEquals(result.size(), 2);
        assertEquals(result.get(0).getKey(), "K1");

        Files.deleteIfExists(tempFile);
    }

    @Test
    public void testSkipsInvalidLines() throws IOException {
        Path tempFile = Files.createTempFile("mixed_entries", ".txt");
        try (BufferedWriter writer = Files.newBufferedWriter(tempFile)) {
            writer.write("K1,V1\nBAD_LINE\n,V2\nK3,V3");
        }

        DataReader reader = new DataReader();
        List<CacheEntry> result = reader.readCacheEntries(tempFile.toString());

        // Должен пропустить "BAD_LINE" и строку без ключа ",V2"
        assertEquals(result.size(), 2);
        assertEquals(result.get(0).getKey(), "K1");
        assertEquals(result.get(1).getKey(), "K3");

        Files.deleteIfExists(tempFile);
    }

    @Test(expectedExceptions = IOException.class)
    public void testNonExistentFileThrowsException() throws IOException {
        DataReader reader = new DataReader();
        reader.readCacheEntries("non_existent_directory/file.txt");
    }
}