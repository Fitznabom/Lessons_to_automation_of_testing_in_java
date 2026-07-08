import org.example.NumberComparator;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NumberComparatorTest {

    private final NumberComparator comparator = new NumberComparator();

    @Test
    public void testFirstGreater() {
        Assert.assertEquals(comparator.compare(10, 5), "Первое число больше");
    }

    @Test
    public void testSecondGreater() {
        Assert.assertEquals(comparator.compare(3, 9), "Второе число больше");
    }

    @Test
    public void testEqual() {
        Assert.assertEquals(comparator.compare(7, 7), "Числа равны");
    }
}
