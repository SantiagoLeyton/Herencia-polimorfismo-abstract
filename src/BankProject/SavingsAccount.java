package BankProject;

class SavingsAccount extends BankAccount {
    // Subclass representing a savings account
    private double interestRate;

    // Constructor
    public SavingsAccount(String accountHolder, double balance, double interestRate) {
        super(accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Implement the abstract method
    @Override
    public double calculateInterest() {
        return balance * (interestRate / 100);
    }
}

