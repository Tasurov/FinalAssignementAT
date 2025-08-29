package test;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CreateAccountPage;
import pages.HomePage;
import utilities.BaseClass;
import utilities.RandomValues;


public class RegisterTest extends BaseClass {

    @Test
    public void testUserRegistration() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        CreateAccountPage createAccountPage = new CreateAccountPage(driver);

        driver.get("https://magento.softwaretestingboard.com/customer/account/create/");

        // Генерирај со рандом  податоци
        String firstName = RandomValues.getRandomFirstName();
        String lastName = RandomValues.getRandomLastName();
        String email = RandomValues.getRandomEmail();
        String password = RandomValues.getRandomPassword();



        // Пополни го формуларот
        createAccountPage.enterFirstName(firstName);
        createAccountPage.enterLastName(lastName);
        createAccountPage.enterEmail(email);
        createAccountPage.enterPassword(password);
        createAccountPage.enterConfirmPassword(password);
        createAccountPage.submitForm();





        Thread.sleep(5000); // Ако може, замени со explicit wait

        // Проверка дали регистрацијата е успешна
        Assert.assertTrue(createAccountPage.isRegistrationSuccessful(), "Registration was successful!");

        // печатење генерирани податоци за регистрација
        System.out.println("Generated Email: " + email);
        System.out.println("Generated Password: " + password);
    }
}