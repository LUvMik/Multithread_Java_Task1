package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Task5 {
    private static final Logger LOGGER = LogManager.getLogger(Task5.class);

    public static void main(String[] args) throws InterruptedException {
        Thread interruptible = new Thread(() -> {
            try {
                LOGGER.info("{} sleep for 1 second", Thread.currentThread().getName());
                Thread.sleep(1_000);
            } catch (InterruptedException e) {
                LOGGER.info("{} get InterruptedException during sleep", Thread.currentThread().getName());
                Thread.currentThread().interrupt(); //TODO!
            }
        });

        interruptible.start();
        Thread.sleep(200);
        interruptible.interrupt();
        interruptible.join();
    }
}
