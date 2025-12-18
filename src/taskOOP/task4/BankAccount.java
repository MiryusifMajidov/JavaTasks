package taskOOP.task4;

public abstract class BankAccount {
    public double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public abstract void withdraw(double amount);

    void deposit(double amount) {
        balance += amount;
    }
}
