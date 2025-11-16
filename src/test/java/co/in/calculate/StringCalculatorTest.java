package co.in.calculate;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class StringCalculatorTest {

    @Test
    public void checkHasNumbers() {
        StringCalculator calci = new StringCalculator();
        assertTrue(0 != calci.add("34,87,98"));
    }


}