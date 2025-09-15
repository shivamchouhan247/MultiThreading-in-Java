package multiThreading.session2Locking.locks;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;

public class ReadWriteLocking {
    private double balance = 100;

    private final ReadWriteLock lock = new ReentrantReadWriteLock(true);
    private final Lock writelock = lock.writeLock();
    private final Lock readLock = lock.readLock();

    // withdraw
    public void withdraw(Double amount) {
        System.out.println(Thread.currentThread().getName() + " withdrawal is processing...");
        try {
            if (writelock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                System.out.println(Thread.currentThread().getName()+" withdraw lock acquired...");
                try {
                    if (balance >= amount) {
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + "  Withdraw...." + amount);
                    } else {
                        System.out.println(Thread.currentThread().getName() + " insufficient amount!!!");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
        System.out.println(Thread.currentThread().getName()+" withdraw lock released...");

                    writelock.unlock();
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " Try again...");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }
        if (Thread.currentThread().isInterrupted()) {
            System.out.println(Thread.currentThread().getName() + " something went wrong try after some time.....");
        }
    }

    // addBalance
    public void addBalance(Double amount) {
        System.out.println(Thread.currentThread().getName()+" addBalance is processing...");
        try {
            if (writelock.tryLock(2000, TimeUnit.MILLISECONDS)) {
    System.out.println(Thread.currentThread().getName()+" addBalance lock acquired...");

                try{
                Double amnt = Math.abs(amount);

                balance += amnt;
                System.out.println(Thread.currentThread().getName() + " Balance is added :" + amnt);
                }catch(Exception e){
                    e.printStackTrace();
                }finally{
                    writelock.unlock();
                    System.out.println(Thread.currentThread().getName()+" addBalance lock is released...");

                }
            } else {
                System.out.println(Thread.currentThread().getName() + " try after again");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println(Thread.currentThread().getName() + " something went wrong try after sometime..");
        }
    }
    // checkBalance
    public void checkBalance(){
        System.out.println(Thread.currentThread().getName()+" checkBalance is processing...");
        readLock.lock();
    System.out.println(Thread.currentThread().getName()+" checkBalance lock acquired...");

        try{
            System.out.println(Thread.currentThread().getName()+" Available Balance is "+balance);
        }catch(Exception e){

        }finally{
        System.out.println(Thread.currentThread().getName()+" checkBalance lock released...");

            readLock.unlock();
        }
    }


    public static void main(String[] args) {
        ReadWriteLocking account=new ReadWriteLocking();
        Runnable withdraw =()->{
            for(int i=1;i<=2;i++){
                account.withdraw(10d);
            }
        };
        Runnable addBalance =()->{
            for(int i=1;i<=2;i++){
                account.addBalance(10d);
            }
        };
        Runnable checkBalance =()->{
            for(int i=1;i<=2;i++){
                account.checkBalance();
            }
        };

        Thread withdrawThread=new Thread(withdraw,"withdrawThread");
        Thread addBalanceThread =new Thread(addBalance,"addBalanceThread");
        Thread checkBlncThread1=new Thread(checkBalance,"checkBalanceThread 1");
        Thread checkBlncThread2=new Thread(checkBalance,"checkBalanceThread 2");

        withdrawThread.start();
        addBalanceThread.start();
        checkBlncThread1.start();
        checkBlncThread2.start();
    }

}
