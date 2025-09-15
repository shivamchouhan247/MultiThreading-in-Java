package multiThreading.session2Locking.cyclicbarrier;

import java.lang.reflect.Executable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarrierExample1 {
    public static void main(String[] args) {
        int numberOfSystem=4;
        CyclicBarrier barrier=new CyclicBarrier(numberOfSystem,()->System.out.println("All System are up and running , Initialization Completed"));

        Thread webServerThread=new Thread(new Subsystem("Web Server", 2000, barrier));
        Thread databaseThread=new Thread(new Subsystem("Database", 3000, barrier));
        Thread cacheThread=new Thread(new Subsystem("Cache", 4000, barrier));
        Thread messagingServiceThread=new Thread(new Subsystem("Messaging Service", 5000, barrier));

        webServerThread.start();
        databaseThread.start();
        cacheThread.start();
        messagingServiceThread.start();

        barrier.reset();

        //Cyclic Barrier Does not wait the current Thread.
        // System.out.println("All System are up and running , Initialization Completed");


    }

    private static class Subsystem implements Runnable {
        private String name;
        private int initialization;
        private final CyclicBarrier barrier;

        public Subsystem(String name, int initialization, CyclicBarrier barrier) {
            this.name = name;
            this.initialization = initialization;
            this.barrier = barrier;
        }

        @Override
        public void run() {
            try {
                System.out.println(name + " initialization started...");
                Thread.sleep(initialization);
                System.out.println(name + " initialization completed...");
                barrier.await();
            } catch (Exception e) {
                System.out.println("Exception Occurried!");
            }
        }
    }
}
