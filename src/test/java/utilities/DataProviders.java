package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
    @DataProvider(name = "randomRegistrationData")
    public Object[][] dynamicRegistrationData() {
        return new Object[][] {
                {
                        RandomValues.getRandomFirstName(),
                        RandomValues.getRandomLastName(),
                        RandomValues.getRandomEmail(),
                        RandomValues.getRandomPassword()
                }
        };
    }
}
