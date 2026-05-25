package util;

import exception.InvalidDataException;
import org.testng.annotations.Test;

public class DataValidatorTest {

    @Test
    public void testValidLineDoesNotThrow() throws InvalidDataException {
        DataValidator.validateLine("validKey,validValue");
    }

    @Test(expectedExceptions = InvalidDataException.class)
    public void testEmptyLineThrowsException() throws InvalidDataException {
        DataValidator.validateLine("   ");
    }

    @Test(expectedExceptions = InvalidDataException.class)
    public void testMissingCommaThrowsException() throws InvalidDataException {
        DataValidator.validateLine("InvalidFormatNoComma");
    }
}