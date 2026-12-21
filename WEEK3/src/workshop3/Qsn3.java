package workshop3;

public class Qsn3 {

    public Qsn3() {
        // Constructor
    }

    public static void main(String[] args) {

        // Create a BankAccount object
        BankAccount account = new BankAccount();

        // Assign values
        account.accountNumber = 1001;
        account.accountHolderName = "Prabesh Ghimire";
        account.accountHolderAddress = "Biratnagar, Nepal";
        account.setBalance(50000.75);

        // Display details
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Balance: " + account.getBalance());
        System.out.println("Account Holder Name: " + account.accountHolderName);
        System.out.println("Account Holder Address: " + account.accountHolderAddress);
    }
}