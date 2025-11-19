package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Task7 {
    private static final Logger LOGGER = LogManager.getLogger(Task7.class);
    private static final int DURATION_MS = 500;

    public static void main(String[] args) throws InterruptedException {
        YieldTask yielding = new YieldTask(true);
        YieldTask greedy = new YieldTask(false);

        Thread yieldThread = new Thread(yielding);
        Thread greedyThread = new Thread(greedy);

        yieldThread.start();
        greedyThread.start();
        yieldThread.join();
        greedyThread.join();

        LOGGER.info("YieldThread (yield) -> {} iterations", yielding.getIterations());
        LOGGER.info("GreedyThread (!yield) -> {} iterations", greedy.getIterations());
    }

    private static final class YieldTask implements Runnable {
        private final boolean useYield;
        private long iterations;

        YieldTask(boolean useYield) {
            this.useYield = useYield;
        }

        @Override
        public void run() {
            long end = System.nanoTime() + DURATION_MS * 1_000_000;
            while (System.nanoTime() < end) {
                iterations++;
                if (useYield) {
                    Thread.yield();
                }
            }
            LOGGER.info("{} ended: useYield={}, итераций {}", Thread.currentThread().getName(), useYield, iterations);
        }

        long getIterations() {
            return iterations;
        }
    }
}
