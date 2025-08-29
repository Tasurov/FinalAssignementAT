package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.BasePage;

public class CreateAccountPage extends BasePage {

    //Локатори
    private By firstNameInput = By.xpath("//input[@id='firstname']");
    private By lastNameInput = By.xpath("//input[@id='lastname']");
    private By emailInput = By.xpath("//input[@id='email_address']");
    private By passwordInput = By.xpath("//input[@id='password']");
    private By confirmPasswordInput = By.xpath("//input[@id='password-confirmation']");
    private By createAccountBtn = By.xpath("//button[@title='Create an Account']");
    private By successMsg = By.xpath("//div[contains(@class, 'message-success')]");


    // Методи
    public CreateAccountPage(WebDriver driver) {
        super(driver);
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void enterConfirmPassword(String password) {
        driver.findElement(confirmPasswordInput).sendKeys(password);
    }

    public void submitForm() {
        driver.findElement(createAccountBtn).click();
    }

    public boolean isRegistrationSuccessful() {
        return driver.findElements(successMsg).size() > 0;
    }
}