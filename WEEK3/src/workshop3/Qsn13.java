package workshop3;

public class Qsn13 {

    public Qsn13() {
        // Constructor
    }

    public static void main(String[] args) {

        // Object using no-argument constructor
        BankAccount account1 = new BankAccount();

        // Object using two-parameter constructor
        BankAccount account2 = new BankAccount(1001, 50000);

        // Object using four-parameter constructor
        BankAccount account3 = new BankAccount(
                1002,
                75000,
                "Prabesh Ghimire",
                "Biratnagar, Nepal"
        );

        // Display account details
        System.out.println("Account 1:");
        account1.display();

        System.out.println("Account 2:");
        account2.display();

        System.out.println("Account 3:");
        account3.display();
    }
}