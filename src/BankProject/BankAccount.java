package BankProject;

abstract class BankAccount {
    // Abstract parent class representing a bank account
    protected String accountHolder;
    protected double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Abstract method to calculate interest
    public abstract double calculateInterest();

    // Method to display account details
    public void displayAccountInfo() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
        System.out.println("Calculated Interest: $" + calculateInterest());
    }
}
