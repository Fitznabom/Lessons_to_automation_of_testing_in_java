import org.example.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("Сложение двух положительных чисел")
    void testAdd() {
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    @DisplayName("Вычитание, дающее отрицательный результат")
    void testSubtract() {
        assertEquals(-2, calc.subtract(3, 5));
    }

    @Test
    @DisplayName("Умножение на ноль")
    void testMultiplyByZero() {
        assertEquals(0, calc.multiply(100, 0));
    }

    @Test
    @DisplayName("Целочисленное деление")
    void testDivide() {
        assertEquals(2, calc.divide(10, 4));
    }

    @Test
    @DisplayName("Выброс исключения при делении на ноль")
    void testDivideByZero() {
        Exception exception = assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
        assertEquals("Деление на ноль запрещено", exception.getMessage());
    }
}