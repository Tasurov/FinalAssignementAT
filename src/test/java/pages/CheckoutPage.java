package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utilities.BasePage;

public class CheckoutPage extends BasePage {

    private By firstNameInput = By.xpath("//input[@name='firstname']");
    private By lastNameInput = By.xpath("//input[@name='lastname']");
    private By streetInput = By.xpath("//input[@name='street[0]']");
    private By cityInput = By.xpath("//input[@name='city']");
    private By zipInput = By.xpath("//input[@name='postcode']");
    private By countryDropdown = By.name("country_id");
    private By phoneInput = By.xpath("//input[@name='telephone']");

    private By regionDropdown = By.xpath("//select[@name='region_id']");
    private By nextBtn = By.xpath("//button[@data-role='opc-continue']");
    private By placeOrderBtn = By.xpath("//button[@title='Place Order']");
    private By bestWayShippingRadio = By.xpath("//input[@type='radio' and @value='tablerate_bestway']");
    private By orderSuccessMessage = By.xpath("//div[contains(text(),'Thank you for your purchase!')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillShippingDetails(String firstName, String lastName, String street, String city, String zip, String phone) {
        WebElement firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        if (firstNameField.getAttribute("value").isEmpty()) {
            firstNameField.sendKeys(firstName);
        }

        WebElement lastNameField = driver.findElement(lastNameInput);
        if (lastNameField.getAttribute("value").isEmpty()) {
            lastNameField.sendKeys(lastName);
        }

        driver.findElement(streetInput).sendKeys(street);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(zipInput).sendKeys(zip);
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void selectCountry(String countryName) {
        WebElement dropdown = driver.findElement(countryDropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(countryName);
    }

    public void selectRegion(String regionName) {
        WebElement regionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(regionDropdown));
        Select select = new Select(regionElement);
        select.selectByVisibleText(regionName);
    }

    public void clickNext() {
        WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(nextBtn));
        nextButton.click();
    }

    public void placeOrder() {
        WebElement placeOrderButton = wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn));
        placeOrderButton.click();
    }
    public void selectBestWayShipping() {
        driver.findElement(bestWayShippingRadio).click();
    }

    public boolean isOrderSuccessVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessMessage)).isDisplayed();
    }
}