package multiThreading.session1;

public class Practice1 {
    public static void main(String[] args) {

        Runnable r1 = () -> {
            for(int i=0;i<20000;i++){    
                
                    }
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName());
                Thread.yield();
            }
        };

        
        Thread t1=new Thread(r1);
        Thread t2=new Thread(r1);

        t1.start();
        try{
            t1.join();
        }catch(Exception e){

        }
        
        t2.start();
    }
}
