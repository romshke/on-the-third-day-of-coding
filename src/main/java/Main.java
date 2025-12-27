import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static boolean isContainLowerCase(String password) {
        return password.matches(".*[a-z].*");
    }

    private static boolean isContainUpperCase(String password) {
        return password.matches(".*[A-Z].*");
    }

    private static boolean isContainDigit(String password) {
        return password.matches(".*[1-9].*");
    }

    private static boolean isContainSpecialCharacter(String password) {
        return password.matches(".*[!@#$%^&*].*");
    }

    private static int getMaxCharacterFrequency(String password) {
        int maxFrequency = 0;
        Map<Character, Integer> frequencies = new HashMap<>();

        for (char c : password.toCharArray()) {
            int count = frequencies.getOrDefault(c, 0) + 1;
            maxFrequency = Math.max(maxFrequency, count);
            frequencies.put(c, count);
        }

        return maxFrequency;
    }

    private static boolean hasAtLeast30PercentSameCharacter(int length, int frequency) {
        return (double) frequency / length >= 0.3;
    }

    private static double calculatePasswordSecurity(String password) {
        double security = password.length();
        int length = password.length(), frequency = getMaxCharacterFrequency(password);

        if (!isContainLowerCase(password)) {
            security *= 0.75;
        }

        if (!isContainUpperCase(password)) {
            security *= 0.75;
        }

        if (!isContainDigit(password)) {
            security *= 0.75;
        }

        if (!isContainSpecialCharacter(password)) {
            security *= 0.75;
        }

        if (hasAtLeast30PercentSameCharacter(length, frequency)) {
            security -= frequency;
        }

        return security;
    }

    static String findPasswordWithMaxSecurity(File file) {
        String passwordWithMaxSecurity = "";
        double maxPasswordSecurity = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String password = scanner.nextLine();

                if (!password.isBlank()) {
                    double passwordSecurity = calculatePasswordSecurity(password);

                    if (passwordSecurity > maxPasswordSecurity) {
                        maxPasswordSecurity = passwordSecurity;
                        passwordWithMaxSecurity = password;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return passwordWithMaxSecurity;
    }

    public static void main(String[] args) {
        File file = new File("src/main/resources/hyperskill-dataset-119008610.txt");
        System.out.println(findPasswordWithMaxSecurity(file));
    }
}
