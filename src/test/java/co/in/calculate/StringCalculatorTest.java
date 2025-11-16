package co.in.calculate;

import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;

import static org.junit.jupiter.api.Assertions.assertTrue;

class StringCalculatorTest {

    @Test
    void worksWithSingleNumber() throws InvalidNumberException {
        StringCalculator calci = new StringCalculator();
        assertTrue(3 == calci.add("3"));
    }

    @Test
    void sumOfAllNumbersMatches() throws InvalidNumberException {
        StringCalculator calci = new StringCalculator();
        assertTrue(35 == calci.add("34,1"));
    }

    @Test
    void numbersAreAddedIgnoringOtherCharacters() throws InvalidNumberException {
        StringCalculator calci = new StringCalculator();
        assertTrue(1223 == calci.add("34;,\n11 89"));
    }

    @Test
    void errorForNegativeNumbers() {
        StringCalculator calci = new StringCalculator();
        try {
            calci.add("-34,1");
        } catch (InvalidNumberException exception) {
            assertTrue(StringUtils.isNotBlank(exception.getMessage()));
            assertTrue(exception.getMessage().contains("-34"));
            assertTrue("negative numbers not allowed -34".equalsIgnoreCase(exception.getMessage()));
        }
    }

}