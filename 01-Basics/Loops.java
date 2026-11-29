import java.util.Scanner;

public class Loops {

    // While Loop and Break
    public static void whileLoopExample() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int a = scanner.nextInt();

            if (a == 0) {
                break;
            }

            System.out.println(a * 2);
        }
    }

    // Increment Operators
    public static void incrementExample() {
        int a = 2;

        System.out.println(a++);
        System.out.println(a);

        a = 4;

        System.out.println(++a);
        System.out.println(a);
    }

    // Swapping Variable Values
    public static void swapExample(int a, int b) {
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    // Finding Even Numbers Using For Loop
    public static void evenNumbersExample(int a, int b) {
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        for (int i = a; i < b; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }

    // Using Math.min() and Math.max()
    public static void evenNumbersWithMath(int a, int b) {
        for (int i = Math.min(a, b); i < Math.max(a, b); i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }

    // Incrementing by 2 to Print Even Numbers
    public static void evenNumbersByTwo(int a, int b) {
        if (a % 2 != 0) {
            a = a + 1;
        }

        for (int i = a; i < b; i += 2) {
            System.out.println(i);
        }
    }

    // Incrementing a Variable Inside and Outside the Loop
    public static void doubleIncrementExample() {
        int a;

        for (a = 1; a < 10; a++) {
            System.out.println(a++);
        }

        System.out.println("end: " + a);
    }

    public static void main(String[] args) {

        // Call the examples here to test them

        incrementExample();

        // Uncomment the following methods to test other examples:
        // whileLoopExample();
        // swapExample(10, 5);
        // evenNumbersExample(2, 10);
        // evenNumbersWithMath(10, 2);
        // evenNumbersByTwo(2, 10);
        // doubleIncrementExample();
    }
}
