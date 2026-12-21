package workshop3;

// Customer class
class Customer {

    private int customerId;
    private String name;
    private BankAccount account;

    // Parameterized constructor
    public Customer(int customerId, String name, BankAccount account) {
        this.customerId = customerId;
        this.name = name;
        this.account = account;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public BankAccount getAccount() {
        return account;
    }

    // Setters
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccount(BankAccount account) {
        this.account = account;
    }
}

public class Qsn12 {

    public static void main(String[] args) {

        // Create BankAccount objects
        BankAccount account1 = new BankAccount(1001, 50000);
        BankAccount account2 = new BankAccount(1002, 75000);

        // Create Customer objects
        Customer customer1 = new Customer(1, "Prabesh Ghimire", account1);
        Customer customer2 = new Customer(2, "Ram Sharma", account2);

        // Display customer details
        System.out.println("Customer 1");
        System.out.println("ID: " + customer1.getCustomerId());
        System.out.println("Name: " + customer1.getName());
        System.out.println("Account Number: " + customer1.getAccount().accountNumber);
        System.out.println("Balance: " + customer1.getAccount().getBalance());

        System.out.println();

        System.out.println("Customer 2");
        System.out.println("ID: " + customer2.getCustomerId());
        System.out.println("Name: " + customer2.getName());
        System.out.println("Account Number: " + customer2.getAccount().accountNumber);
        System.out.println("Balance: " + customer2.getAccount().getBalance());

        System.out.println();

        // Demonstrate setters
        customer1.setName("Hari Prasad");
        customer1.getAccount().setBalance(60000);

        System.out.println("After Updating Customer 1");
        System.out.println("Name: " + customer1.getName());
        System.out.println("Balance: " + customer1.getAccount().getBalance());
    }
}