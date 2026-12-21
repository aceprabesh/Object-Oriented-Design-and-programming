package workshop3;

public class BankAccount {

    // Attributes
    int accountNumber;
    private double balance;
    String accountHolderName;
    String accountHolderAddress;

    // No-argument constructor
    public BankAccount() {
        accountNumber = 0;
        balance = 0.0;
        accountHolderName = "Unknown";
        accountHolderAddress = "Not Provided";
    }

    // Constructor with account number and balance
    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Parameterized constructor
    public BankAccount(int accountNumber, double balance, String accountHolderName, String accountHolderAddress) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountHolderName = accountHolderName;
        this.accountHolderAddress = accountHolderAddress;
    }

    // Deposit money
    public void depositMoney(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    // Withdraw money
    public void withdrawMoney(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
            System.out.println("Current Balance: " + balance);
        }
    }

    // Getter
    public double getBalance() {
        return balance;
    }

    // Setter
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Display method
    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Holder Address: " + accountHolderAddress);
        System.out.println();
    }
}