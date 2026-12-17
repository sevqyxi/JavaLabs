package task1;

import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        Random random = new Random();

        Account[] accounts = new Account[100];
        Thread[] threads = new Thread[3000];

        int totalBefore = 0;
        int totalAfter = 0;

        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(i, random.nextInt(5000) + 1);
            totalBefore += accounts[i].getBalance();
        }

        System.out.println("Total before: " + totalBefore);

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                Account from = accounts[random.nextInt(accounts.length)];
                Account to = accounts[random.nextInt(accounts.length)];
                int amount = random.nextInt(1000) + 1;

                bank.transfer(from, to, amount);
            });

            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        for (int i = 0; i < accounts.length; i++) {
            totalAfter += accounts[i].getBalance();
        }

        System.out.println("Total after: " + totalAfter);

        if (totalBefore == totalAfter) {
            System.out.println("Test passed");
        } else {
            System.out.println("Test failed");
        }
    }
}