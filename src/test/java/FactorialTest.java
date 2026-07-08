import org.example.Factorial;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {

    private final Factorial factorial = new Factorial();

    @Test
    @DisplayName("Факториал положительного числа")
    void testPositive() {
        assertEquals(120, factorial.calculate(5));
    }

    @Test
    @DisplayName("Факториал нуля равен единице")
    void testZero() {
        assertEquals(1, factorial.calculate(0));
    }

    @Test
    @DisplayName("Выброс исключения при отрицательном числе")
    void testNegative() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> factorial.calculate(-3));
        assertEquals("Число не может быть отрицательным", exception.getMessage());
    }
}