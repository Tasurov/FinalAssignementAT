package utilities;

import java.util.Random;

public class RandomValues {

    // За name и firstname
    private static final String[] names = {"Ana", "Boris", "Maja", "Ivan", "Sara", "Elena"};
    private static final String[] surnames = {"Petrovska", "Ilievski", "Stojanovska", "Trajanovski", "Krstevska"};
    private static final Random random = new Random();

    public static String getRandomFirstName() {
        return names[random.nextInt(names.length)];
    }

    public static String getRandomLastName() {
        return surnames[random.nextInt(surnames.length)];
    }

    // za email adresa
    public static String getRandomEmail() {
        long timestamp = System.currentTimeMillis();
        return "user" + timestamp + "@testmail.com";
    }

    // za random password
    public static String getRandomPassword() {
        return "Pass" + (1000 + random.nextInt(9000)) + "!";
    }
}

