package multiThreading.session2Locking.locks;

public class ThreadCommunication {
    public static class SharedResource {
        int count;
        boolean hasCount;

        SharedResource(int count) {
            this.count = count;
            // hasCount = true;
        }
    }

    public static class Producer {
        SharedResource resource;

        Producer(SharedResource resource) {
            this.resource = resource;
        }

        public int produce(int val) {
            synchronized (resource) {
                try {
                    while (resource.hasCount) {
                        resource.wait();
                    }
                    resource.count = val;
                    System.out.println(Thread.currentThread().getName() + " " + resource.count);

                    resource.hasCount = true;
                    resource.notify();
                } catch (Exception e) {

                }
                return resource.count;
            }
        }
    }

    public static class Consumer {
        SharedResource resource;

        Consumer(SharedResource resource) {
            this.resource = resource;
        }

        public int consumed() {
            synchronized (resource) {
                int val = -1;
                try {
                    while (!resource.hasCount) {
                        resource.wait();
                    }
                    System.out.println(Thread.currentThread().getName() + " " + resource.count);
                    resource.hasCount = false;
                    resource.notify();
                } catch (Exception e) {

                }
                return val;
            }
        }
    }

    public static void main(String[] args) {

        SharedResource count = new SharedResource(0);

        Producer producer = new Producer(count);
        Consumer consumer = new Consumer(count);

        Runnable taskToProduce = () -> {
            for (int i = 1; i <= 5; i++) {
               producer.produce(i);
            }
        };
        Runnable taskToConsume = () -> {
            for (int i = 1; i <= 5; i++) {
                consumer.consumed();

            }
        };

        Thread thread1 = new Thread(taskToProduce, "Producer - ");
        Thread thread2 = new Thread(taskToConsume, "Consumer - ");

        thread1.start();
        thread2.start();
    }
}
