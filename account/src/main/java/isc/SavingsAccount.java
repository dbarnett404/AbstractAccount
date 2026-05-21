public class SavingsAccount {
    private double balance;
    private int accountNumber;
    private double interestRate;

    public SavingsAccount(double initialBalance, double interestRate, int accountNumber) {
        this.balance = initialBalance;
        this.interestRate = interestRate;
        this.accountNumber = accountNumber;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public void applyInterest() {
        balance += balance * interestRate;
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}