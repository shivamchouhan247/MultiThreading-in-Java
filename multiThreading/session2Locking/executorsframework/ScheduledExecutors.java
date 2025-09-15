package multiThreading.session2Locking.executorsframework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutors {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

        // Example 1 -> perform task after fixed delay
        // scheduler.schedule(()->System.out.println("hello"), 2, TimeUnit.SECONDS);
        // scheduler.shutdown();

        // Example 2 -> perform task at fixed rate after fixed delay

        int count[] = { 0 };
        Runnable task = () -> {
            count[0]++;
            long start = System.currentTimeMillis() / 1000;
            System.out.println(Thread.currentThread().getName() +
                    " - Task " + count[0] + " started at " + start);

            try {
                Thread.sleep(5000); // long-running work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            long end = System.currentTimeMillis() / 1000;
            System.out.println(Thread.currentThread().getName() +
                    " - Task " + count[0] + " finished at " + end);
        };

        scheduler.scheduleAtFixedRate(task, 0, 1, TimeUnit.SECONDS);
        scheduler.schedule(() -> {
            System.out.println("initiating scheduler shutdown...");
            scheduler.shutdown();
        }, 15, TimeUnit.SECONDS);

        // Example 3 -> schedulerWithFixedDelay-> perform's task at fixed delay after the end of one task and start of the next, always ensure no overlapping of task.
        System.out.println("-----------------------");
        scheduler.scheduleWithFixedDelay(()->System.out.println("hello"),0,2,TimeUnit.SECONDS);

       ScheduledFuture<?> future= scheduler.schedule(()->scheduler.shutdown(), 5, TimeUnit.SECONDS);

       Executors.newCachedThreadPool();

       
    }
    
}
