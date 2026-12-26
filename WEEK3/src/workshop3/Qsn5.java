package workshop3;

public class Qsn5 {

    public Qsn5() {
        // Constructor
    }

    public static void main(String[] args) {

        // Create a BankAccount object
        BankAccount account = new BankAccount();

        // Initialize attributes
        account.accountNumber = 1001;
        account.accountHolderName = "Prabesh Ghimire";
        account.accountHolderAddress = "Biratnagar, Nepal";
        account.setBalance(10000);

        // Deposit money
        account.depositMoney(5000);

        // Withdraw money
        account.withdrawMoney(3000);
    }
}