package multiThreading.session2Locking.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private final Lock lock = new ReentrantLock();

    public void outerMethod() {
        try{
                lock.lockInterruptibly();
                try {
                    System.out.println(Thread.currentThread().getName() + " Outer Method");
                    innerMethod();

                } finally {
                    lock.unlock();
                }
            }catch(Exception e){
                
            }
    }

    public void innerMethod() {
        lock.lock();
        try {
            try {
                Thread.sleep(2000);
            } catch (Exception InterruptedException) {
            }
            System.out.println(Thread.currentThread().getName() + " inner Method");
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantLockExample obj = new ReentrantLockExample();

        Runnable task = () -> {
            obj.outerMethod();
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();
    }
}
