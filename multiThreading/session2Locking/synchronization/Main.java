package multiThreading.session2Locking.synchronization;

public class Main {
public static void main(String[] args) {
    BankAccount sbi=new BankAccount(100);

    Runnable task= ()->{
        sbi.withdraw(50);
    };

    Thread t1=new Thread(task,"Thread 1");
    Thread t2=new Thread(task,"Thread 2");

    t1.start();
    t2.start();


}
}
