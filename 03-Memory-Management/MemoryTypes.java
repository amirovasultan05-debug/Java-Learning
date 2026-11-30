public class MemoryTypes {

    // Instance Variables
    int b = 6; // Instance primitive variable
    Account account1 = new Account(); // Instance reference variable

    // Static Variables
    static int c = 7; // Static primitive variable
    static Account account2 = new Account(); // Static reference variable

    public static void main(String[] args) {

        // Local Variables
        int a = 5; // Local primitive variable
        Account account3 = new Account(); // Local reference variable

    }
}

class Account {
    int balance;
}
