import org.example.TriangleArea;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleAreaTest {

    private final TriangleArea areaCalc = new TriangleArea();

    @Test
    @DisplayName("Площадь стандартного треугольника со сторонами 3, 4, 5")
    void testValidTriangle() {
        assertEquals(6.0, areaCalc.calculate(3, 4, 5), 0.001);
    }

    @Test
    @DisplayName("Выброс исключения при нулевой стороне")
    void testInvalidSide() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> areaCalc.calculate(0, 4, 5));
        assertEquals("Стороны должны быть положительными числами", exception.getMessage());
    }

    @Test
    @DisplayName("Выброс исключения при нарушении неравенства треугольника")
    void testImpossibleTriangle() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> areaCalc.calculate(1, 2, 10));
        assertEquals("Из таких сторон невозможно составить треугольник", exception.getMessage());
    }
}
