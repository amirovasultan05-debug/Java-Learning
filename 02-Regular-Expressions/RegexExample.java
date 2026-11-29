import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class RegexExample {

    // Example 1: Checking if the input contains only digits
    public static void checkDigits(String input) {
        String regex = "\\d+";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        if (matcher.matches()) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    // Example 2: Using Pattern.matches()
    public static void checkDigitsWithPattern(String input) {
        String regex = "\\d+";

        boolean onlyDigits = Pattern.matches(regex, input);
        System.out.println(onlyDigits ? "Yes" : "No");
    }

    // Example 3: Using String.matches()
    public static void checkDigitsWithString(String input) {
        String regex = "\\d+";

        boolean onlyDigits = input.matches(regex);
        System.out.println(onlyDigits ? "Yes" : "No");
    }

    // Example 4: Searching for a word inside a sentence
    public static void findWord(String input) {
        String regex = "java";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    // Example 5: Validating input with Regex
    // Requirements: Exactly 10 characters, at least one uppercase letter and one digit
    public static void validateInput(String input) {
        String regex = "^(?=.*[A-Z])(?=.*\\d).{10}$";

        boolean isCorrectInput = input.matches(regex);
        System.out.println(isCorrectInput ? "Yes" : "No");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Example 1
        // checkDigits("234324");

        // Example 2
        // checkDigitsWithPattern("234324");

        // Example 3
        // checkDigitsWithString("234324");

        // Example 4
        // findWord("OOP in java language");

        // Example 5
        System.out.print("Enter input: ");
        String input = scanner.next();
        validateInput(input);
    }
}
