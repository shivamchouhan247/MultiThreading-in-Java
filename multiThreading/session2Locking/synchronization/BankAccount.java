package multiThreading.session2Locking.synchronization;

public class BankAccount {
    private int balance = 100;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public synchronized void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " " + " started withdraw...");
        if (balance >= amount) {

            try {
                // simulating the synchronized keyword drawback
                System.out.println(Thread.currentThread().getName() + " is Processing Withdrawal ");

                Thread.sleep(3000); // so for this time other thread need to wait or infinite wait.

                balance -= amount;
                System.out.println(
                        Thread.currentThread().getName() + " completed withdraw. remaining balance :" + balance);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println(Thread.currentThread().getName() + " insufficient amount :" + amount
                    + " ,available balance :" + balance);
        }
    }
}
