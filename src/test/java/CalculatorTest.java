import org.example.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Сложение двух чисел должно возвращать их сумму")
    void shouldReturnSumWhenTwoNumbersAdded() {
        int a = 5;
        int b = 3;
        int result = calculator.add(a, b);

        assertEquals(8, result);
    }

    @Test
    @DisplayName("Вычитание должно возвращать разность двух чисел")
    void shouldReturnDifferenceWhenTwoNumbersSubtracted() {
        int a = 10;
        int b = 4;
        int result = calculator.subtract(a, b);

        assertEquals(6, result);
    }

    @Test
    @DisplayName("Умножение двух чисел должно возвращать их произведение")
    void shouldReturnProductWhenTwoNumbersMultiplied() {
        int a = 6;
        int b = 7;
        int result = calculator.multiply(a, b);

        assertEquals(42, result);
    }

    @Test
    @DisplayName("Деление двух чисел должно возвращать точный дробный результат")
    void shouldReturnQuotientWhenTwoNumbersDivided() {
        int a = 5;
        int b = 2;
        double result = calculator.divide(a, b);

        assertEquals(2.5, result, 0.0001);
    }

    @Test
    @DisplayName("Деление на ноль должно выбрасывать ArithmeticException")
    void shouldThrowArithmeticExceptionWhenDividedByZero() {
        int a = 10;
        int b = 0;

        assertThrows(ArithmeticException.class, () -> calculator.divide(a, b));
    }
}
