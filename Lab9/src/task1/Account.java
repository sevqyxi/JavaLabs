package task1;

public class Account {
    private int balance;
    private int id;

    public Account(int id, int balance) {
        this.id = id;
        this.balance = balance;
    }

    public void withdraw(int amount) {
        balance -= amount;
    }
    public void deposit(int amount) {
        balance += amount;
    }

    public int getId() {
        return id;
    }
    public int getBalance() {
        return balance;
    }

}