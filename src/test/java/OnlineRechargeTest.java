import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Set;

public class OnlineRechargeTest extends BaseTest {

    private static final String PHONE_NUMBER = "297777777";
    private static final String REPLENISHMENT_AMOUNT = "350";
    private static final String EMAIL = "Student05@mail.by";

    private static final By PAY_SECTION = By.id("pay-section");
    private static final By PARTNERS_BLOCK = By.cssSelector("div.pay__partners");
    private static final By PAY_WRAPPER = By.cssSelector("div.pay__wrapper");

    private static final By VISA_LOGO = By.cssSelector("img[alt*='Visa']");
    private static final By MC_LOGO = By.cssSelector("img[alt*='MasterCard']");

    private static final By PHONE_INPUT = By.id("connection-phone");
    private static final By SUM_INPUT = By.id("connection-sum");
    private static final By EMAIL_INPUT = By.id("connection-email");
    private static final By CONTINUE_BTN = By.xpath("//*[@id=\"pay-connection\"]/button");

    private static final By SERVICE_LINK = By.cssSelector("#pay-section .col-12.col-xl-8 a");

    private WebElement findBlock(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void switchToNewTab(int expectedWindowsCount) {
        try {
            wait.until(d -> d.getWindowHandles().size() > expectedWindowsCount);
            Set<String> allHandles = driver.getWindowHandles();
            for (String handle : allHandles) {
                if (!handle.equals(mainWindowHandle)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        } catch (TimeoutException e) {
            Assert.fail("Не удалось дождаться открытия новой вкладки.", e);
        }
    }

    @Test(description = "Проверить название указанного блока")
    public void testBlockTitle() {

        WebElement block = findBlock(PAY_SECTION);
        String title = block.findElement(By.tagName("h2")).getText().trim();

        Assert.assertEquals(title, "ОНЛАЙН ПОПОЛНЕНИЕ\nБЕЗ КОМИССИИ", "Название блока не совпадает");
    }

    @Test(description = "Проверить наличие логотипов платежных систем")
    public void testPaymentLogosPresence() {
        WebElement block = findBlock(PARTNERS_BLOCK);

        boolean visaPresent = !block.findElements(VISA_LOGO).isEmpty();
        Assert.assertTrue(visaPresent, "Логотип платежной системы Visa не найден");

        boolean mcPresent = !block.findElements(MC_LOGO).isEmpty();
        Assert.assertTrue(mcPresent, "Логотип платежной системы Mastercard не найден");
    }

    @Test(description = "Проверка работоспособности ссылки 'Подробнее о сервисе'")
    public void testServiceLink() {
        String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(SERVICE_LINK));
        int windowCountBefore = driver.getWindowHandles().size();

        link.click();
        switchToNewTab(windowCountBefore);

        wait.until(ExpectedConditions.urlContains("poryadok-oplaty-i-bezopasnost-internet-platezhey"));

        driver.close();
        driver.switchTo().window(mainWindowHandle);
    }

    @Test(description = "Заполнить поля и проверить работу кнопки «Продолжить»", dependsOnMethods = {"testBlockTitle"})
    public void testContinueButtonFlow() {

        WebElement block = findBlock(PAY_WRAPPER);
        fillInput(block, PHONE_INPUT, PHONE_NUMBER);
        fillInput(block, SUM_INPUT, REPLENISHMENT_AMOUNT);
        fillInput(block, EMAIL_INPUT, EMAIL);

        WebElement continueBtn = block.findElement(CONTINUE_BTN);
        Assert.assertTrue(continueBtn.isEnabled(), "Кнопка 'Продолжить' должна быть активна перед кликом");

        continueBtn.click();
    }

    private void fillInput(WebElement parentBlock, By inputLocator, String text) {
        WebElement input = parentBlock.findElement(inputLocator);
        input.clear();
        input.sendKeys(text);
    }
}