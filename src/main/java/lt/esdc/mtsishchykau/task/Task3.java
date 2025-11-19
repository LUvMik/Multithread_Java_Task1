package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Task3 {
    private static final Logger LOGGER = LogManager.getLogger(Task3.class);
    private static final int N_LINES = 5;

    public static void main(String[] args) throws InterruptedException {
        Thread child = new Thread(() -> {
            for (int i = 1; i <= N_LINES; i++) {
                LOGGER.info("Child thread: line {}", i);
            }
        }, "task1-child");

        child.start();
        child.join();

        for (int i = 1; i <= N_LINES; i++) {
            LOGGER.info("Main thread: line {}", i);
        }
    }
}
