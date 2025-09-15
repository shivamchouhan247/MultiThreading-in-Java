package multiThreading.session1;

import java.util.concurrent.atomic.AtomicInteger;

public class RaceConditionExample extends Thread {
    static AtomicInteger num = new AtomicInteger(0); // shared variable

    @Override
    public void run() {
        for (int i = 1; i <= 200; i++) {  
               num.incrementAndGet();
          // not synchronized → race condition
            try{
                Thread.sleep(5);
            }catch (Exception e){
                System.err.println(e);
            }
            
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new RaceConditionExample();
        Thread t2 = new RaceConditionExample();

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final value of num: " + num);
    }
}
