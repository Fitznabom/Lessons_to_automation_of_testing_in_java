import org.example.TriangleArea;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleAreaTest {

    private final TriangleArea areaCalc = new TriangleArea();

    @Test
    public void testValidTriangle() {
        Assert.assertEquals(areaCalc.calculate(3, 4, 5), 6.0, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class, expectedExceptionsMessageRegExp =
            "Стороны должны быть положительными числами")
    public void testInvalidSide() {
        areaCalc.calculate(0, 4, 5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class, expectedExceptionsMessageRegExp =
            "Из таких сторон невозможно составить треугольник")
    public void testImpossibleTriangle() {
        areaCalc.calculate(1, 2, 10);
    }
}

