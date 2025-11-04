package JUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import CalculatorModel.CalculatorModel;

// ======================== INTEGRATION TESTS ========================

@DisplayName("Calculator Model - Integration Tests")
@Tag("integration")
@Execution(ExecutionMode.SAME_THREAD)  // Run integration tests sequentially
class CalculatorModelIntegrationTests {

    private CalculatorModel model;

    @BeforeEach
    void setUp() {
        model = new CalculatorModel();
    }

    @Test
    @DisplayName("Integration: Addition with boundary values")
    void testAdditionBoundary() {
        int result = model.add(Integer.MAX_VALUE - 1, 1);
        assertEquals(Integer.MAX_VALUE, result);
    }

    @ParameterizedTest(name = "{index} => Integration: {0} {1} {2} = {3}")
    @CsvSource({
        "10, 5, add, 15",
        "10, 5, sub, 5",
        "10, 5, mul, 50",
        "10, 5, div, 2"
    })
    @DisplayName("Integration: Multiple operations sequentially")
    void testMultipleOperations(int op1, int op2, String operation, int expected) {
        int result = 0;
        
        switch(operation) {
            case "add":
                result = model.add(op1, op2);
                break;
            case "sub":
                result = model.subtract(op1, op2);
                break;
            case "mul":
                result = model.multiply(op1, op2);
                break;
            case "div":
                result = model.divide(op1, op2);
                break;
        }
        
        assertEquals(expected, result, "Operation " + operation + " failed");
    }

    @Test
    @DisplayName("Integration: Factorial after addition")
    void testFactorialAfterAddition() {
        int sum = model.add(3, 2);
        int factorial = model.factorial(sum);
        assertEquals(120, factorial, "Factorial of 5 should be 120");
    }

    @Test
    @DisplayName("Integration: Power after multiplication")
    void testPowerAfterMultiplication() {
        int product = model.multiply(2, 3);
        int power = model.power(2, product);
        assertEquals(64, power, "2^6 should be 64");
    }

    @Test
    @DisplayName("Integration: Chained operations")
    void testChainedOperations() {
        int result1 = model.add(10, 5);      // 15
        int result2 = model.multiply(result1, 2);  // 30
        int result3 = model.divide(result2, 3);    // 10
        
        assertEquals(10, result3, "Chained operations failed");
    }

    @Test
    @DisplayName("Integration: Negation after arithmetic")
    void testNegationAfterArithmetic() {
        int result = model.add(5, 3);        // 8
        int negated = model.negate(result);  // -8
        
        assertEquals(-8, negated);
        assertEquals(0, model.add(result, negated), "Sum of number and its negation should be 0");
    }

    @Test
    @DisplayName("Integration: Error recovery - division by zero")
    @Timeout(value = 2, unit = TimeUnit.SECONDS)
    void testErrorRecovery() {
        assertThrows(ArithmeticException.class, () -> model.divide(10, 0));
        
        // System should recover and work normally
        int validResult = model.add(5, 5);
        assertEquals(10, validResult, "System should recover from error");
    }
}