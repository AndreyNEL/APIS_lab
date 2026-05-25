package util;

import exception.InvalidDataException;

public class DataValidator {
    public static void validateLine(String line) throws InvalidDataException {
        if (line == null || line.trim().isEmpty()) {
            throw new InvalidDataException("Строка пуста или равна null");
        }
        String[] parts = line.split(",");
        if (parts.length != 2) {
            throw new InvalidDataException("Неверный формат строки (ожидалось: ключ,значение): " + line);
        }
        if (parts[0].trim().isEmpty() || parts[1].trim().isEmpty()) {
            throw new InvalidDataException("Ключ или значение не могут быть пустыми пустые значения: " + line);
        }
    }
}