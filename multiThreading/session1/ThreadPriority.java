package multiThreading.session1;

public class ThreadPriority extends Thread {
    public ThreadPriority(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + "  " + Thread.currentThread().getPriority() + " "
                    + " Count : " + i);
        }
    }

    public static void main(String[] args) {
        Thread l = new ThreadPriority("low Priority");

        Thread m = new ThreadPriority("medium Priority");
        Thread h = new ThreadPriority("high Priority");

        l.setPriority(MIN_PRIORITY);
        m.setPriority(NORM_PRIORITY);
        h.setPriority(MAX_PRIORITY);

        l.start();
        m.start();
        h.start();

    }
}
