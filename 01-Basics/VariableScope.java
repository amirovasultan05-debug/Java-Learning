
public class VariableScope {

    // Static variable: belongs to the class
    static int a = 4;

    // Instance variable: belongs to each object
    int b = 2;

    public static void main(String[] args) {

        // Local variable: accessible only inside main()
        int a = 5;

        // Local variable shadows the static variable
        System.out.println(a); // Output: 5

        // Accessing the static variable using class name
        System.out.println(VariableScope.a); // Output: 4

        // Creating an object of VariableScope
        VariableScope vs = new VariableScope();

        // Accessing the static variable again
        System.out.println(VariableScope.a); // Output: 4

        // Accessing the instance variable using object
        System.out.println(vs.b); // Output: 2
    }

    // Static method with two parameters
    public static int sum(int a, int b) {

        // Local variable: stores the sum of parameters
        int c = a + b;

        // Changing the value of the parameter a
        a = 9;

        // Returning the calculated result
        return c;
    }
}
