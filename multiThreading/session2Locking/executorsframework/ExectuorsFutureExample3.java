package multiThreading.session2Locking.executorsframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExectuorsFutureExample3 {
    public static void main(String[] args) {
        ExecutorService executors = Executors.newSingleThreadExecutor();

        Future<Integer> future = executors.submit(() -> {
            try {
                Thread.sleep(2000);
                System.out.println("hello");
            } catch (Exception e) {
                System.out.println("Exception Occur : " + e);
            }
            return 1;
        });

        try {
            System.out.println(future.isDone());

            // Thread.sleep(100);// to insure thread started it's execution
            // future.cancel(false);
            /*If the task has not started yet → it will be prevented from running.
            If the task is already running → it will continue to run (not interrupted), but the future will still be marked as cancelled. */

            future.cancel(true);//mark the future cancel and interrupt the thread in both case.

            Integer val = future.get();
            System.out.println(val);

            System.out.println(future.isDone());
            System.out.println(future.isCancelled());

        } catch (Exception e) {
            System.out.println("Exception Occured : "+e);
        }

        executors.shutdown();
    }
}
