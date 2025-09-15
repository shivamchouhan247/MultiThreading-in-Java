package multiThreading.session2Locking.countdownlatch;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class CDLExampleWithExecutors {

    public static void main(String[] args) {
        // Without CountDownLatch, we would need to explicitly wait for each task to complete using Future.get()
        // This can quickly become cumbersome when handling multiple dependent tasks.
        // Example (commented out below):
        // ExecutorService executors = Executors.newFixedThreadPool(3);
        // Future<String> future1 = executors.submit(new DependentService());
        // Future<String> future2 = executors.submit(new DependentService());
        // Future<String> future3 = executors.submit(new DependentService());
        //
        // try {
        //     future1.get();
        //     future2.get();
        //     future3.get();
        // } catch (Exception e) {
        //     System.out.println("Exception occurred :" + e);
        // }

        // Example using CountDownLatch -> makes the current thread wait until the latch
        // reaches zero, unless interrupted. Useful for coordinating multiple tasks.
        // Note: CountDownLatch is not reusable; once it reaches zero, it cannot be reset.

        int numberOfService = 3;
        CountDownLatch latch = new CountDownLatch(numberOfService);
        ExecutorService executors = Executors.newFixedThreadPool(numberOfService);

        executors.submit(new DependentService(latch));
        executors.submit(new DependentService(latch));
        executors.submit(new DependentService(latch));

        try {
            latch.await(); // waits until all services have called countDown()
            // Alternative: latch.await(2, TimeUnit.SECONDS); -> waits with timeout
        } catch (Exception e) {
            System.out.println("Exception Occured :" + e);
        }

        System.out.println("Main thread proceeding after all services are done.");
        executors.shutdown();

    }

    private static class DependentService implements Callable<String> {
        private final CountDownLatch latch;

        public DependentService(CountDownLatch latch) {
            this.latch = latch;
        }

        @Override
        public String call() throws Exception {
            System.out.println(Thread.currentThread().getName() + " service started...");
            Thread.sleep(3000); // simulate time taken to process a task
            latch.countDown();  // decrement the latch count
            return "ok";
        }
    }
}
