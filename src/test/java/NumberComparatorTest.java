import org.example.NumberComparator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberComparatorTest {

    private final NumberComparator comparator = new NumberComparator();

    @Test
    @DisplayName("Первое число больше второго")
    void testFirstGreater() {
        assertEquals("Первое число больше", comparator.compare(10, 5));
    }

    @Test
    @DisplayName("Второе число больше первого")
    void testSecondGreater() {
        assertEquals("Второе число больше", comparator.compare(3, 9));
    }

    @Test
    @DisplayName("Числа равны")
    void testEqual() {
        assertEquals("Числа равны", comparator.compare(7, 7));
    }
}
