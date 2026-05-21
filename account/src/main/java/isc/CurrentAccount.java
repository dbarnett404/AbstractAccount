public class CurrentAccount {
    private double balance;
    private int accountNumber;
    private double overdraftLimit = 500.0; // Example overdraft limit

    public CurrentAccount(double initialBalance, int accountNumber, double overdraftLimit) {
        this.balance = initialBalance;
        this.accountNumber = accountNumber;
        this.overdraftLimit = overdraftLimit;   
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}