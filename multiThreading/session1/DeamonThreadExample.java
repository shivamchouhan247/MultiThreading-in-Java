package multiThreading.session1;

public class DeamonThreadExample {

    public static void main(String[] args) throws InterruptedException {
        Runnable t1=() -> {
            while(true)
            System.out.println("hello i am deamon thread");
        };
        Runnable t2=() -> {
            
            System.out.println("hello i am user thread");
        };
        Thread thread1=new Thread(t1);
        Thread thread2=new Thread(t2);
        thread1.setDaemon(true);

        thread2.start();
        Thread.sleep(10);
        thread1.start();
    }
}
