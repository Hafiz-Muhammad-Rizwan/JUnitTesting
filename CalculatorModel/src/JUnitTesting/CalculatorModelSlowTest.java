package JUnitTesting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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


@DisplayName("Calculator Model - Slow Tests (Performance/Long-running)")
@Tag("slow")
@Execution(ExecutionMode.SAME_THREAD)  // Run slow tests sequentially
class CalculatorModelSlowTests {

    private CalculatorModel model;

    @BeforeEach
    void setUp() {
        model = new CalculatorModel();
    }

    @Test
    @DisplayName("Slow: Large factorial calculation (13!)")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testLargeFactorial() {
        long startTime = System.currentTimeMillis();
        int result = model.factorial(13);
        long duration = System.currentTimeMillis() - startTime;
        
        assertEquals(6227020800L, (long) result, "13! should be 6227020800");
        assertTrue(duration < 1000, "Factorial calculation took too long: " + duration + "ms");
    }

    @ParameterizedTest(name = "{index} => Slow: {0}^{1}")
    @CsvSource({
        "2, 20, 1048576",
        "3, 15, 14348907",
        "10, 8, 100000000"
    })
    @DisplayName("Slow: Large power calculations")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testLargePowerCalculations(int base, int exp, long expected) {
        long startTime = System.currentTimeMillis();
        int result = model.power(base, exp);
        long duration = System.currentTimeMillis() - startTime;
        
        assertEquals((int) expected, result);
        assertTrue(duration < 2000, "Power calculation took too long: " + duration + "ms");
    }

    @Test
    @DisplayName("Slow: Stress test - 1000 sequential operations")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testStressTestSequentialOperations() {
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i < 1000; i++) {
            model.add(i, i);
            model.multiply(i, 2);
            model.subtract(i, 1);
            
            if (i > 0 && i <= 10) {
                model.factorial(i);
            }
        }
        
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Stress test completed in " + duration + "ms");
        
        assertTrue(duration < 5000, "Stress test took too long: " + duration + "ms");
    }

    @Test
    @DisplayName("Slow: Factorial series calculation")
    @Timeout(value = 8, unit = TimeUnit.SECONDS)
    void testFactorialSeries() {
        long startTime = System.currentTimeMillis();
        
        for (int i = 0; i <= 12; i++) {
            int factorial = model.factorial(i);
            assertNotNull(factorial);
        }
        
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Factorial series completed in " + duration + "ms");
    }

    @Test
    @DisplayName("Slow: Power calculation stress test")
    @Timeout(value = 10, unit = TimeUnit.SECONDS)
    void testPowerStress() {
        long startTime = System.currentTimeMillis();
        
        for (int base = 2; base <= 10; base++) {
            for (int exp = 1; exp <= 15; exp++) {
                int result = model.power(base, exp);
                assertTrue(result > 0);
            }
        }
        
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Power stress test completed in " + duration + "ms");
    }

    @ParameterizedTest(name = "{index} => Large operations")
    @CsvSource({
        "999999, 1, add, 1000000",
        "1000000, 2, mul, 2000000",
        "100, 10, pow, 10000000000"
    })
    @DisplayName("Slow: Large numeric operations")
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testLargeNumericOperations(int val1, int val2, String op, long expected) {
        long startTime = System.currentTimeMillis();
        long result = 0;
        
        switch(op) {
            case "add":
                result = (long) model.add(val1, val2);
                break;
            case "mul":
                result = (long) model.multiply(val1, val2);
                break;
            case "pow":
                result = (long) model.power(val1, val2);
                break;
        }
        
        long duration = System.currentTimeMillis() - startTime;
        assertEquals(expected, result);
        assertTrue(duration < 3000, "Operation took too long");
    }
}