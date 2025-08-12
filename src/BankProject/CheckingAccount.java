package BankProject;

class CheckingAccount extends BankAccount {
    // Subclass representing a checking account
    private double monthlyFee;

    // Constructor
    public CheckingAccount(String accountHolder, double balance, double monthlyFee) {
        super(accountHolder, balance);
        this.monthlyFee = monthlyFee;
    }

    // Implement the abstract method
    @Override
    public double calculateInterest() {
        // Checking accounts might have low or no interest, subtracting fee
        return (balance * 0.01) - monthlyFee;
    }
}
