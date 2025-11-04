package JUnitTesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import CalculatorModel.CalculatorModel;

class CalculatorTest {

    private CalculatorModel model;

    @BeforeEach
    void setUp() {
        model = new CalculatorModel();
    }
    // --- Addition Tests ---
    @Test
    void add_twoPositiveNumbers_returnsSum() {
        assertEquals(7, model.add(3, 4));
    }

    @Test
    void add_twoNegativeNumbers_returnsSum() {
        assertEquals(-9, model.add(-4, -5));
    }

    @Test
    void add_zeroAsOperand_returnsOtherNumber() {
        assertEquals(6, model.add(6, 0));
        assertEquals(3, model.add(0, 3));
    }

    @Test
    void add_maxIntegerOverflow_wrapsAround() {
        assertEquals(Integer.MIN_VALUE, model.add(Integer.MAX_VALUE, 1));
    }

    // --- Division Tests ---
    @Test
    void divide_validNumbers_returnsQuotient() {
        assertEquals(2, model.divide(6, 3));
    }

    @Test
    void divide_negativeNumbers_returnsPositive() {
        assertEquals(2, model.divide(-6, -3));
    }

    @Test
    void divide_byZero_throwsException() {
        assertThrows(ArithmeticException.class, () -> model.divide(5, 0));
    }

    @Test
    void divide_zeroNumerator_returnsZero() {
        assertEquals(0, model.divide(0, 7));
    }

    // --- Factorial Tests ---
    @Test
    void factorial_zero_returnsOne() {
        assertEquals(1, model.factorial(0));
    }

    @Test
    void factorial_positiveNumber_returnsCorrectValue() {
        assertEquals(120, model.factorial(5));
    }

    @Test
    void factorial_negativeNumber_throwsException() {
        assertThrows(ArithmeticException.class, () -> model.factorial(-3));
    }

    // --- Power Tests ---
    @Test
    void power_positiveBaseAndExponent_returnsResult() {
        assertEquals(27, model.power(3, 3));
    }

    @Test
    void power_zeroExponent_returnsOne() {
        assertEquals(1, model.power(8, 0));
    }

    @Test
    void power_zeroBase_returnsZero() {
        assertEquals(0, model.power(0, 5));
    }

    // --- Negate Tests ---
    @Test
    void negate_positiveNumber_returnsNegative() {
        assertEquals(-4, model.negate(4));
    }

    @Test
    void negate_negativeNumber_returnsPositive() {
        assertEquals(5, model.negate(-5));
    }

    @Test
    void negate_zero_returnsZero() {
        assertEquals(0, model.negate(0));
    }
}