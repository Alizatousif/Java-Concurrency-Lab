
package lab7;

import java.util.concurrent.locks.ReentrantLock;

class SharedResource {

    ReentrantLock lock = new ReentrantLock();

    void display() {

        lock.lock();

        try {
            System.out.println(
                Thread.currentThread().getName()
                + " is accessing resource."
            );
        } finally {
            lock.unlock();
        }
    }
}

public class LockDemo {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread t1 = new Thread(
            () -> resource.display(), "Thread 1");

        Thread t2 = new Thread(
            () -> resource.display(), "Thread 2");

        t1.start();
        t2.start();
    }
}
