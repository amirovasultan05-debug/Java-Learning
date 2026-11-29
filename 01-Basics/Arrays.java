import java.util.Arrays;
import java.util.Scanner;

public class ArraysExample {

    // Reading Array Elements and Printing Even Numbers
    public static void evenNumbersExample() {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] numbers = new int[size];

        // Reading Array Elements
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }

        // Printing Even Numbers
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                System.out.print(numbers[i] + " ");
            }
        }
    }

    // Creating and Reading a String Array
    public static String[] readWords() {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        String[] words = new String[size];

        for (int i = 0; i < words.length; i++) {
            words[i] = scanner.next();
        }

        return words;
    }

    // Printing an Array Using Arrays.toString()
    public static void printArrayUsingArraysClass(String[] words) {
        System.out.println(Arrays.toString(words));
    }

    // Finding the First Odd Number
    public static void findFirstOddNumber(int[] numbers) {
        boolean oddNumberExist = false;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) {
                System.out.println(numbers[i]);
                oddNumberExist = true;
                break;
            }
        }

        // Checking if an Odd Number Exists
        if (!oddNumberExist) {
            System.out.println("Not exist");
        }
    }

    // Printing Array Elements Using For-Each Loop
    public static void printArray(int[] numbers) {
        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }

    // Printing String Array Elements Using a Method
    public void printWords(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }

    public static void main(String[] args) {

        // Example 1: Finding Even Numbers
        // evenNumbersExample();

        // Example 2: Reading and Printing String Array
        // String[] words = readWords();
        // printArrayUsingArraysClass(words);

        // Example 3: Finding the First Odd Number
        int[] numbers = {2, 4, 7, 8, 10};
        findFirstOddNumber(numbers);

        // Example 4: Using For-Each Loop
        // printArray(numbers);

        // Example 5: Calling a Non-Static Method
        // String[] words = {"Java", "Python", "C++"};
        // ArraysExample obj = new ArraysExample();
        // obj.printWords(words);
    }
}
