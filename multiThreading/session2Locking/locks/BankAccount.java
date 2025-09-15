package multiThreading.session2Locking.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private int balance = 100;

    BankAccount(int balance) {
        this.balance = balance;
    }

    Lock lock = new ReentrantLock();

    public void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " started withdrawal....");

        // if (lock.tryLock()) {
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                try {
                    if (balance >= amount) {
                        // Time taken for processing accessing Database and performing operations
                        System.out.println(Thread.currentThread().getName() + " is Processing Withdrawal ");
                        Thread.sleep(3000);

                        balance -= amount;
                        System.out.println(Thread.currentThread().getName()
                                + " Completed Withdrawal. Remaining Balance :" + balance);

                    } else {
                        System.out.println(Thread.currentThread().getName() + " insufficient amount");
                    }
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                    // System.out.println(Thread.currentThread().getName() + " is interrupted during
                    // withdrawal ");
                } finally {
                    lock.unlock();
                }

            } else {
                System.out.println(Thread.currentThread().getName() + " lock is not available");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }

        if (Thread.currentThread().isInterrupted()) {
            // logging best practice for monitoring of system
            System.out.println(Thread.currentThread().getName() + " is interrupted during withdrawal ");
        }
    }
}
