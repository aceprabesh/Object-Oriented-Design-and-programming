package workshop3;

public class Qsn10 {

    public Qsn10() {
        // Constructor
    }

    public static void main(String[] args) {

        // Create a BankAccount object
        BankAccount account = new BankAccount(
                1001,
                50000.75,
                "Prabesh Ghimire",
                "Biratnagar, Nepal"
        );

        // Access balance using the getter method
        System.out.println("Account Balance: " + account.getBalance());
    }
}