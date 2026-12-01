package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "-4, -7, -11",
            "-8, 3, -5",
            "0, 9, 9",
            "9, 0, 9",
            "0, 0, 0",
            "0.1, 0.2, 0.3"
    })
    void addReturnsSum(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "9, 4, 5",
            "4, 9, -5",
            "-3, -7, 4",
            "0, 6, -6",
            "6, 0, 6",
            "5, 5, 0",
            "3.75, 1.5, 2.25"
    })
    void subtractReturnsDifference(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "0, 5, 0",
            "0.5, 0.25, 0.125"
    })
    void multiplyReturnsProduct(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "12, 3, 4",
            "7, 2, 3.5",
            "2, 7, 0.2857142857142857",
            "-9, 3, -3",
            "9, -3, -3",
            "-9, -3, 3",
            "0, 5, 0",
            "1, 0.25, 4"
    })
    void divideReturnsQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "2, 4, 16",
            "-2, 3, -8",
            "-2, 4, 16",
            "3, 0, 1",
            "-3, 0, 1",
            "0, 4, 0",
            "2, -3, 0.125",
            "-2, -3, -0.125",
            "-2, -2, 0.25",
            "1.5, 2, 2.25",
            "1, -2147483648, 1"
    })
    void powerReturnsResult(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "25, 5",
            "0, 0",
            "0.04, 0.2",
            "2, 1.4142135623730951"
    })
    void sqrtReturnsRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorialReturnsResult(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    @Test
    void divideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(7, 0));
    }

    @Test
    void divideZeroByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    @Test
    void divideByNegativeZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(7, -0.0));
    }

    @Test
    void powerZeroNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -2));
    }

    @Test
    void sqrtNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-9));
    }

    @Test
    void factorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    @Test
    void factorialOverflow() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }

    @Test
    void factorialLargeOverflow() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));
    }
}
