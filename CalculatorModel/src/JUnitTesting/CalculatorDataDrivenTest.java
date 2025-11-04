package JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import CalculatorModel.CalculatorModel;

class CalculatorDataDrivenTest {

    private final CalculatorModel calculator = new CalculatorModel();

    // ADDITION TESTS
    @ParameterizedTest
    @CsvFileSource(resources = "/add_valid.csv", numLinesToSkip = 1)
    void add_validInputs_returnsExpected(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b),
            () -> "Addition failed for inputs: " + a + ", " + b);
    }

    // DIVISION TESTS (Handles divide by zero and valid divisions)
    @ParameterizedTest
    @CsvFileSource(resources = "/divide_invalid.csv", numLinesToSkip = 1)
    void divide_inputs_handleBoundaries(int a, int b, String expected) {
        try {
            int result = calculator.divide(a, b);

            // If we reach here, no exception was thrown
            if (expected.equalsIgnoreCase("Exception")) {
                fail("Expected ArithmeticException for divide(" + a + ", " + b + ")");
            } else {
                // Only parse if it's not "Exception"
                int expectedValue = Integer.parseInt(expected);
                assertEquals(expectedValue, result,
                    () -> "Division result mismatch for: " + a + " / " + b);
            }

        } catch (ArithmeticException e) {
            // Exception was thrown
            if (!expected.equalsIgnoreCase("Exception")) {
                fail("Unexpected ArithmeticException for divide(" + a + ", " + b + 
                     "). Expected: " + expected);
            }
            // If expected is "Exception", test passes
        }
    }

    // FACTORIAL TESTS (Handles negative input and overflow)
    @ParameterizedTest
    @CsvFileSource(resources = "/factorial_valid_invalid.csv", numLinesToSkip = 1)
    void factorial_inputs_returnExpectedOrException(int n, String expected) {
        try {
            int result = calculator.factorial(n);

            if (expected.equalsIgnoreCase("Exception")) {
                fail("Expected exception for factorial(" + n + ")");
            } else {
                int expectedValue = Integer.parseInt(expected);
                assertEquals(expectedValue, result,
                    () -> "Factorial mismatch for input: " + n);
            }

        } catch (ArithmeticException e) {
            if (!expected.equalsIgnoreCase("Exception")) {
                fail("Unexpected ArithmeticException for factorial(" + n + 
                     "). Expected: " + expected);
            }
            // If expected is "Exception", test passes
        }
    }
}