package test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utilities.BaseClass;
import utilities.RandomValues;

public class EndToEndTest extends BaseClass {

    @Test
    public void testFullPurchaseFlow() throws InterruptedException {

        HomePage homePage = new HomePage(driver);
        CreateAccountPage createAccountPage = new CreateAccountPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // 1. Отвори страница за регистрација
        driver.get("https://magento.softwaretestingboard.com/customer/account/create/");

        // 2. Генерирај случајни податоци за нов корисник
        String firstName = RandomValues.getRandomFirstName();
        String lastName = RandomValues.getRandomLastName();
        String email = RandomValues.getRandomEmail();
        String password = RandomValues.getRandomPassword();

        // 3. Пополни ја формата за регистрација
        createAccountPage.enterFirstName(firstName);
        createAccountPage.enterLastName(lastName);
        createAccountPage.enterEmail(email);
        createAccountPage.enterPassword(password);
        createAccountPage.enterConfirmPassword(password);
        createAccountPage.submitForm();

        // Валидација на успешна регистрација
        Assert.assertTrue(createAccountPage.isRegistrationSuccessful(), "Регистрацијата не беше успешна!");


        // 4. Додавање два производи во кошничката со валидација дали се појавува added
        productPage.addFirstJacketProductToCart();
        productPage.validateAddToCart();

        productPage.addSecondJacketProductToCart();
        productPage.validateAddToCart();

        // 5. Checkout процес
        cartPage.openCartPopup();
        cartPage.proceedToCheckout();

        checkoutPage.fillShippingDetails(firstName, lastName, "Test Street 1", "Skopje", "35004", "071234567");
        checkoutPage.selectCountry("United States");
        checkoutPage.selectRegion("Alabama");
        checkoutPage.selectBestWayShipping();

        checkoutPage.clickNext();
        Thread.sleep(3000);
        checkoutPage.placeOrder();

        // 8. Валидација на успешна нарачка
        Thread.sleep(3000);
        String confirmationMessage = driver.findElement(
                By.xpath("//span[@class='base' and @data-ui-id='page-title-wrapper']")
        ).getText();
        Assert.assertEquals(confirmationMessage, "Thank you for your purchase!", "Пораката за потврда на нарачка не се совпаѓа!");

        // 9. Логови од регистрација
        System.out.println("Генериран Email: " + email);
        System.out.println("Генерирана Лозинка: " + password);
    }
}