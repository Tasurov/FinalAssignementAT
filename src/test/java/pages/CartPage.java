package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utilities.BasePage;



public class CartPage extends BasePage {

    // Икона на кошничка (горен десен агол)
    private By cartIcon = By.xpath("//a[contains(@class,'showcart')]");

    // Копче „Proceed to Checkout“ (се наоѓа во popup-от внатре)
    private By proceedToCheckoutBtn = By.xpath("//button[contains(@class,'checkout')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Отвори го popup-от на кошничката
    public void openCartPopup() {
        WebElement cart = wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
        cart.click();
    }

    // Кликни директно „Proceed to Checkout“ од popup
    public void proceedToCheckout() {
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutBtn));
        checkoutBtn.click();
    }
}