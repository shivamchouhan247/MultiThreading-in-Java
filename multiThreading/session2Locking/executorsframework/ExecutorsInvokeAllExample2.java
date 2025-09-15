package multiThreading.session2Locking.executorsframework;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecutorsInvokeAllExample2 {
    public static void main(String[] args) throws Exception {
        ExecutorService executors = Executors.newFixedThreadPool(2);
        Callable<Integer> callable1 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 1");
            return 1;
        };
        Callable<Integer> callable2 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 2");
            return 2;
        };
        Callable<Integer> callable3 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 3");
            return 3;
        };

        List<Callable<Integer>> tasks = Arrays.asList(callable1, callable2, callable3);

        List<Future<Integer>> futures = executors.invokeAll(tasks);
        // List<Future<Integer>> futures= executors.invokeAll(tasks,1,TimeUnit.SECONDS);

        for (Future future : futures) {
            System.out.println(future.get());
        }

       
        System.out.println("-----------------------------------------");

        //invoke any takes list of takes and return the future of task which completed execution first and cancel all remaining
        
        try {

            Integer f = executors.invokeAny(tasks);
            System.out.println(f);
        } catch (Exception e) {
            e.printStackTrace();
        }
        

        System.out.println("----------------------------------------");
         executors.shutdown();

        System.out.println("Hello from Main Thread");

        Thread.sleep(1000);
        System.out.println(executors.isTerminated());// return true when all task are done by thread and shutdown

    }
}
