package multiThreading.session2Locking.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairnessExample {
    private final Lock lock=new ReentrantLock(true);

    Runnable task =()->{
        lock.lock();
        try{
            System.out.println(Thread.currentThread().getName()+" lock is acquired.");
            Thread.sleep(1000);
        }catch(InterruptedException e){

        }finally{
            System.out.println(Thread.currentThread().getName()+" lock is released!");
            lock.unlock();
        }
    };
public static void main(String[] args) {
    FairnessExample obj=new FairnessExample();

    Thread t1=new Thread(obj.task,"Thread 1");
    Thread t2=new Thread(obj.task,"Thread 2");
    Thread t3=new Thread(obj.task,"Thread 3");

    t1.start();
    t2.start();
    t3.start();
}
}
