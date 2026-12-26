package workshop3;

public class Qsn4 {

    public Qsn4() {
        // Constructor
    }

    public static void main(String[] args) {

        // Create an object of BankAccount
        BankAccount account = new BankAccount();

        // Initialize the attributes
        account.accountNumber = 1001;
        account.accountHolderName = "Prabesh Ghimire";
        account.accountHolderAddress = "Biratnagar, Nepal";
        account.setBalance(50000.75);

        // Display the values
        System.out.println("Account Number: " + account.accountNumber);
        System.out.println("Balance: " + account.getBalance());
        System.out.println("Account Holder Name: " + account.accountHolderName);
        System.out.println("Account Holder Address: " + account.accountHolderAddress);
    }
}