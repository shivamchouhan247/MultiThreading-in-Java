package multiThreading.session2Locking.locks;

import javafx.concurrent.Task;

public class DeadLockExample {

    public static class Pen {

        public synchronized void writeWithPenAndPapper(Paper paper) {
            System.out
                    .println(Thread.currentThread().getName() + " is using pen " + this + " trying to use paper");
            paper.finishedWriting();
        }

        public synchronized void finishedWriting() {
            System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
        }
    }

    public static class Paper {

        public synchronized void writeWithPaperAndPen(Pen pen) {
            System.out.println(Thread.currentThread().getName() + " is using paper " + this + " trying to to use pen");
            pen.finishedWriting();
        }

        public synchronized void finishedWriting() {
            System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
        }
    }

    public static class Task1 implements Runnable {
        private Pen pen;
        private Paper paper;

        Task1(Pen pen, Paper paper) {
            this.pen = pen;
            this.paper = paper;
        }

        @Override
        public void run() {
            synchronized(paper){
                pen.writeWithPenAndPapper(paper);
            }
        }
    }

    public static class Task2 implements Runnable {
        private Pen pen;
        private Paper paper;

        Task2(Pen pen, Paper paper) {
            this.pen = pen;
            this.paper = paper;
        }

        @Override
        public void run() {
            paper.writeWithPaperAndPen(pen);
        }
    }

    public static void main(String[] args) {
        Paper paper = new Paper();
        Pen pen = new Pen();

        Task1 task1 = new Task1(pen, paper);
        Task2 task2 = new Task2(pen, paper);

        Thread thread1 = new Thread(task1, "Thread1->");
        Thread thread2 = new Thread(task2, "Thread2->");

        thread1.start();
        thread2.start();
    }
}
