package task1;

public class Bank {
    public void transfer(Account from, Account to, int amount) {
        if (from == to || amount <= 0) {
            return;
        }
        Account first = from;
        Account second = to;

        if (from.getId() > to.getId()) {
            first = to;
            second = from;
        }

        synchronized (first) {
            synchronized (second) {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                }
            }
        }
    }
}