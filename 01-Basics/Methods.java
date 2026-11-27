public class Methods {
    public static void main(String[] args){

        int sumResult = sum(10,4);
        System.out.println(sumResult);

        int subtractResult = subtract(8,6);
        System.out.println(subtractResult);

        int multiplyResult = multiply(3,7);
        System.out.println(multiplyResult);

        double divideResult = divide(6,3);
        System.out.println(divideResult);
        System.out.printf("%.2f", divideResult);

    }

    public static int sum(int a, int b){
        int c = a + b;
        return c;
    }

    public static int subtract(int a, int b){
        int c = a - b;
        return c;
    }

    public static int multiply(int a, int b){
        int c = a * b;
        return c;
    }

    public static double divide(int a, int b){
        double c = a / b;
        return c;
    }
}
