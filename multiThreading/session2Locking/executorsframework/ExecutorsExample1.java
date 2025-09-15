package multiThreading.session2Locking.executorsframework;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public class ExecutorsExample1 {

    public static void main(String[] args) throws Exception {

        // Prior to Executors Framework need to create and manage Thread
        // long startTime=System.currentTimeMillis();
        // Thread[] threads=new Thread[10];
        // for(int i=1;i<=10;i++){
        // int finalI=i;
        // threads[i-1]=new Thread(()-> System.out.println(factorial(finalI)));
        // threads[i-1].start();
        // }

        // for(Thread thread: threads){
        // try{
        // thread.join();
        // }catch(Exception e){
        // }
        // }
        // System.out.println("Time Taken to Complete the task :"+
        // (System.currentTimeMillis() - startTime));

        // Using Executors Framework

        // 1 Executor -> drawback not termination or anything just have execute method.
        // long startTime=System.currentTimeMillis();
        // Executor executor=Executors.newFixedThreadPool(3);
        // // ExecutorService singleThread=Executors.newSingleThreadExecutor();
        // for(int i=1;i<=10;i++){
        // int finalI=i;
        // executor.execute(()->System.out.println(factorial(finalI)));
        // }
        // System.out.println("Time Taken to complete the task :"+
        // (System.currentTimeMillis()-startTime));

        // Using ExecutorService -> Utility interface which has all methods
        long startTime = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        // ExecutorService singleThread=Executors.newSingleThreadExecutor();
        for (int i = 1; i <= 10; i++) {
            int finalI = i;
            executor.submit(() -> System.out.println(factorial(finalI)));
            // Enhanced version of executor -> it uses callable which has return type
            // Future<Long> future=executor.submit(()->factorial(finalI));
            // try{
            // System.out.println(future.get());
            // }catch(Exception e ){

            // }
        }
        executor.shutdown();
        executor.awaitTermination(10000, TimeUnit.MILLISECONDS); 
        // wait till executation is completed
        // while (!executor.isTerminated()) {
        // }
        System.out.println("Time Taken to complete the task :" + (System.currentTimeMillis() - startTime));

        Callable<String> callable = () -> "callable";
        FutureTask<String> futureTask = new FutureTask<>(callable);

        Thread t = new Thread(futureTask);
        t.start();
        System.out.println(futureTask.get());

    }

    public static long factorial(int n) {
        try {
            Thread.sleep(500);
        } catch (Exception e) {

        }
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}
