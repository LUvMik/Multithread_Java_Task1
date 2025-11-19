package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Task6 {
    private static final Logger LOGGER = LogManager.getLogger(Task6.class);
    private static final int DURATION_MS = 500;

    public static void main(String[] args) throws InterruptedException {
        BusyTask walkTask = new BusyTask();
        BusyTask talkTask = new BusyTask();

        Thread walkMin = new Thread(walkTask);
        Thread runMax = new Thread(talkTask);
        walkMin.setPriority(Thread.MIN_PRIORITY);
        runMax.setPriority(Thread.MAX_PRIORITY);

        walkMin.start();
        runMax.start();
        walkMin.join();
        runMax.join();

        LOGGER.info("MinPriority (MIN_PRIORITY) -> {} iterations", walkTask.getIterations());
        LOGGER.info("MaxPriority (MAX_PRIORITY) -> {} iterations", talkTask.getIterations());
    }

    private static final class BusyTask implements Runnable {
        private long iterations;


        @Override
        public void run() {
            long end = System.nanoTime() + DURATION_MS * 1_000_000;
            while (System.nanoTime() < end) {
                iterations++;
            }
            LOGGER.info("{} ended after {} iterations", Thread.currentThread().getName(), iterations);
        }

        long getIterations() {
            return iterations;
        }
    }
}
