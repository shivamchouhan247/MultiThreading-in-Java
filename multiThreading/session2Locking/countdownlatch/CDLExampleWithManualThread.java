package multiThreading.session2Locking.countdownlatch;

import java.util.concurrent.CountDownLatch;

public class CDLExampleWithManualThread {

    public static void main(String[] args) {
        int numberOfService = 3;
        CountDownLatch latch = new CountDownLatch(numberOfService);
        for (int i = 0; i < numberOfService; i++) {
            new Thread(new DependentService(latch)).start();
        }
        try {
            latch.await();
        } catch (Exception e) {
            System.out.println("Exception Occurred :" + e);

        }

        System.out.println("Main thread proceeding after all services are done.");
    }

    private static class DependentService implements Runnable {
        private final CountDownLatch latch;

        public DependentService(CountDownLatch latch) {
            this.latch = latch;
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " service started...");
            try {
                Thread.sleep(1000);// time taken to process task

            } catch (Exception e) {
                System.out.println("Exception Occurred :" + e);
            } finally {
                latch.countDown();
            }
        }
    }
}
