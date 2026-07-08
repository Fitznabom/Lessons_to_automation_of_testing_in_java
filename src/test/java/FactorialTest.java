import org.example.Factorial;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialTest {

    private final Factorial factorial = new Factorial();

    @Test
    public void testPositive() {
        Assert.assertEquals(factorial.calculate(5), 120L);
    }

    @Test
    public void testZero() {
        Assert.assertEquals(factorial.calculate(0), 1L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class, expectedExceptionsMessageRegExp = "Число не может быть отрицательным")
    public void testNegative() {
        factorial.calculate(-3);
    }
}

