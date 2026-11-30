
package lab7;

class CalculationThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Calculation: " + (i * i));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return;
            }
        }
        System.out.println("Calculation completed.");
    }
}

class LoggingThread extends Thread {

    private volatile boolean running = true;

    public void stopThread() {
        running = false;
        interrupt();
    }

    public void run() {
        while (running) {
            System.out.println("Logging: Thread is running...");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                if (!running) {
                    break;
                }
            }
        }
        System.out.println("Logging thread stopped.");
    }
}

public class MultithreadingDemo {

    public static void main(String[] args)
            throws InterruptedException {

        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        t1.start();
        t2.start();

        Thread.sleep(3000);

        t2.stopThread();

        t1.join();
        t2.join();

        System.out.println("All threads completed.");
    }
}
