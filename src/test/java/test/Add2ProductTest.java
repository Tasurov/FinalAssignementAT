package test;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utilities.BaseClass;

public class Add2ProductTest extends BaseClass {

    @Test
    public void testAddTwoProductsAndCheckout() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        driver.get("https://magento.softwaretestingboard.com/customer/account/login/");

        // Се логирам со зачувани податоци од регистрација
        loginPage.login("user1754924558520@testmail.com", "Pass6965!");

        // Додавам 1 производ со валидација дали се појавува added
        productPage.addFirstJacketProductToCart();
        productPage.validateAddToCart();

        // Додавам 2 производ со валидација дали се појавува added
        productPage.addSecondJacketProductToCart();
        productPage.validateAddToCart();

        // Checkout процес
        cartPage.openCartPopup();
        cartPage.proceedToCheckout();

        checkoutPage.fillShippingDetails("", "", "Test Street 1", "Skopje", "35004", "071234567");

        checkoutPage.selectCountry("United States");
        checkoutPage.selectRegion("Alabama");
        checkoutPage.selectBestWayShipping();

        checkoutPage.clickNext();
        Thread.sleep(3000);
        checkoutPage.placeOrder();
        Thread.sleep(3000);

        Assert.assertEquals(driver.findElement(By.xpath("//span[@class='base' and @data-ui-id='page-title-wrapper']")).getText(),
                "Thank you for your purchase!",
                "Purchase confirmation message mismatch!");
    }
}
