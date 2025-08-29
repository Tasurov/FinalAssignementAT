package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.BasePage;

import java.time.Duration;

public class ProductPage extends BasePage {
    private JavascriptExecutor js;
    private WebDriverWait wait;

    private By jacketsLink = By.xpath("//a[text()='Jackets']");
    private By addToCartButton = By.xpath("//button[@id='product-addtocart-button']");

    private By firstProductLink = By.xpath("//a[@class='product-item-link' and normalize-space()='Proteus Fitness Jackshirt']");
    private By firstProductSize = By.xpath("//div[@id='option-label-size-143-item-170']");
    private By firstProductColor = By.xpath("//div[@id='option-label-color-93-item-49']");

    private By secondProductLink = By.xpath("//a[@class='product-item-link' and normalize-space()='Montana Wind Jacket']");
    private By secondProductSize = By.xpath("//div[@id='option-label-size-143-item-168']");
    private By secondProductColor = By.xpath("//div[@id='option-label-color-93-item-58']");

    public ProductPage(WebDriver driver) {
        super(driver);
        this.js = (JavascriptExecutor) driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMenPageAndClickJackets() {
        driver.get("https://magento.softwaretestingboard.com/men.html");
        clickElement(jacketsLink);
    }

    public void addFirstJacketProductToCart() {
        openMenPageAndClickJackets();
        clickElement(firstProductLink);
        clickElement(firstProductSize);
        clickElement(firstProductColor);
        clickElement(addToCartButton);
    }

    public void addSecondJacketProductToCart() {
        openMenPageAndClickJackets();
        clickElement(secondProductLink);
        clickElement(secondProductSize);
        clickElement(secondProductColor);
        clickElement(addToCartButton);
    }

    private void clickElement(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        js.executeScript("arguments[0].click();", element);
    }

    public void validateAddToCart() {
        By addToCartButton = By.id("product-addtocart-button");
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        shortWait.pollingEvery(Duration.ofMillis(100));

        boolean isTextChanged = shortWait.until(d ->
                d.findElement(addToCartButton).findElement(By.tagName("span")).getText().equals("Added")
        );

        if (isTextChanged) {
            System.out.println("Button text successfully changed to 'Added'.");
        } else {
            throw new RuntimeException("Button text did not change to 'Added'.");
        }
    }
}