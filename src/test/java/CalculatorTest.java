import org.example.Calculator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    public void testAdd() {
        Assert.assertEquals(calc.add(5, 3), 8);
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(calc.subtract(3, 5), -2);
    }

    @Test
    public void testMultiplyByZero() {
        Assert.assertEquals(calc.multiply(100, 0), 0);
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(calc.divide(10, 4), 2);
    }

    @Test(expectedExceptions = ArithmeticException.class, expectedExceptionsMessageRegExp = "Деление на ноль запрещено")
    public void testDivideByZero() {
        calc.divide(10, 0);
    }
}

