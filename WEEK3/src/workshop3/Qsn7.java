package workshop3;

public class Qsn7 {

    public Qsn7() {
        // Constructor
    }

    public static void main(String[] args) {

        // Create an object using the parameterized constructor
        BankAccount account = new BankAccount(
                1001,
                50000.75,
                "Prabesh Ghimire",
                "Biratnagar, Nepal"
        );

        // Print the account details
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Balance: " + account.getBalance());
        System.out.println("Account Holder Name: " + account.accountHolderName);
        System.out.println("Account Holder Address: " + account.accountHolderAddress);
    }
}