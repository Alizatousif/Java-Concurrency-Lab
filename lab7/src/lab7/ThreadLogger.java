
package lab7;

import java.util.concurrent.locks.ReentrantLock;

public class ThreadLogger {

    public static void main(String[] args) {

    	// Fair ReentrantLock prevents thread starvation by granting access in FIFO order
    	final ReentrantLock lock = new ReentrantLock(true);

        Runnable task = () -> {

            lock.lock();

            try {
                System.out.println(
                    Thread.currentThread().getName()
                    + " is accessing the shared resource."
                );

            } finally {
                lock.unlock();
            }
        };

        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();
    }
}
