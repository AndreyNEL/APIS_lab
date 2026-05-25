package util;

import entity.CacheEntry;
import exception.InvalidDataException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DataReader {
    public List<CacheEntry> readCacheEntries(String filePath) throws IOException {
        // Использование преимуществ Java 8 Stream API для чтения файлов
        try (Stream<String> lines = Files.lines(Paths.get(filePath))) {
            return lines
                    .map(line -> {
                        try {
                            DataValidator.validateLine(line);
                            String[] parts = line.split(",");
                            return new CacheEntry(parts[0].trim(), parts[1].trim());
                        } catch (InvalidDataException e) {
                            // Если строка некорректна, возвращаем null для последующей фильтрации
                            return null;
                        }
                    })
                    .filter(entry -> entry != null) // Пропуск некорректных записей
                    .collect(Collectors.toList());
        }
    }
}