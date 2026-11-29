import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if (a > b) {
            System.out.println("a is greater than b");
        }
        else if (b > a){
            System.out.println("b is greater than a");
        }
        else {
            System.out.println("They are equal");
        }

    }
}
