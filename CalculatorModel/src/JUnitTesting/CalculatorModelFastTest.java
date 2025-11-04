package JUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import CalculatorModel.CalculatorModel;

@DisplayName("Calculator Model Fast Tests")
@Tag("fast")
class CalculatorModelFastTests {

    private CalculatorModel model;

    @BeforeEach
    void setUp() {
        model = new CalculatorModel();
    }

    // Addition tests with multiple parameters
    @ParameterizedTest(name = "{index} => {0} + {1} = {2}")
    @CsvSource({
        "1, 2, 3",
        "0, 0, 0",
        "-1, 1, 0",
        "100, 200, 300",
        "-50, -50, -100"
    })
    @DisplayName("Addition with various inputs")
    void testAddition(int a, int b, int expected) {
        int result = model.add(a, b);
        assertEquals(expected, result, "Addition failed for " + a + " + " + b);
    }

    // Subtraction tests
    @ParameterizedTest(name = "{index} => {0} - {1} = {2}")
    @CsvSource({
        "5, 3, 2",
        "0, 0, 0",
        "10, -5, 15",
        "-10, -5, -5",
        "1, 1, 0"
    })
    @DisplayName("Subtraction with various inputs")
    void testSubtraction(int a, int b, int expected) {
        int result = model.subtract(a, b);
        assertEquals(expected, result, "Subtraction failed for " + a + " - " + b);
    }

    // Multiplication tests
    @ParameterizedTest(name = "{index} => {0} * {1} = {2}")
    @CsvSource({
        "2, 3, 6",
        "0, 100, 0",
        "-2, 3, -6",
        "-2, -3, 6",
        "1, 1, 1"
    })
    @DisplayName("Multiplication with various inputs")
    void testMultiplication(int a, int b, int expected) {
        int result = model.multiply(a, b);
        assertEquals(expected, result, "Multiplication failed for " + a + " * " + b);
    }

    // Division tests
    @ParameterizedTest(name = "{index} => {0} / {1} = {2}")
    @CsvSource({
        "10, 2, 5",
        "9, 3, 3",
        "-10, 2, -5",
        "0, 5, 0",
        "100, 10, 10"
    })
    @DisplayName("Division with valid inputs")
    void testDivision(int a, int b, int expected) {
        int result = model.divide(a, b);
        assertEquals(expected, result, "Division failed for " + a + " / " + b);
    }

    // Division by zero error tests
    @ParameterizedTest(name = "{index} => Dividing {0} by 0 throws exception")
    @ValueSource(ints = {0, 1, -1, 100, -50})
    @DisplayName("Division by zero throws ArithmeticException")
    void testDivisionByZero(int numerator) {
        assertThrows(ArithmeticException.class, 
            () -> model.divide(numerator, 0),
            "Division by zero should throw ArithmeticException");
    }

    // Factorial tests
    @ParameterizedTest(name = "{index} => {0}! = {1}")
    @CsvSource({
        "0, 1",
        "1, 1",
        "5, 120",
        "6, 720",
        "10, 3628800"
    })
    @DisplayName("Factorial calculation with valid inputs")
    void testFactorial(int n, int expected) {
        int result = model.factorial(n);
        assertEquals(expected, result, "Factorial failed for " + n);
    }

    // Factorial negative number tests
    @ParameterizedTest(name = "{index} => {0}! throws exception for negative")
    @ValueSource(ints = {-1, -5, -100})
    @DisplayName("Factorial with negative numbers throws exception")
    void testFactorialNegative(int n) {
        assertThrows(ArithmeticException.class,
            () -> model.factorial(n),
            "Factorial of negative number should throw ArithmeticException");
    }

    // Power tests
    @ParameterizedTest(name = "{index} => {0}^{1} = {2}")
    @CsvSource({
        "2, 3, 8",
        "5, 2, 25",
        "10, 0, 1",
        "2, 10, 1024",
        "0, 5, 0"
    })
    @DisplayName("Power calculation with various exponents")
    void testPower(int base, int exp, int expected) {
        int result = model.power(base, exp);
        assertEquals(expected, result, "Power failed for " + base + "^" + exp);
    }

    // Negation tests
    @ParameterizedTest(name = "{index} => negate({0}) = {1}")
    @CsvSource({
        "5, -5",
        "-10, 10",
        "0, 0",
        "100, -100",
        "-1, 1"
    })
    @DisplayName("Negation with various inputs")
    void testNegate(int n, int expected) {
        int result = model.negate(n);
        assertEquals(expected, result, "Negation failed for " + n);
    }
}
