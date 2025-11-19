package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Task2 {
    public static void main(String[] args) throws InterruptedException {
        T1Runnable delegate = new T1Runnable();
        T1Thread thread = new T1Thread(delegate);
        thread.start();
        thread.join();
    }

    private static class T1Thread extends Thread {
        private static final Logger LOGGER = LogManager.getLogger(T1Thread.class);

        T1Thread(Runnable target) {
            super(target);
        }

        @Override
        public void run() {
            LOGGER.info("T1Thread started");
            super.run();
            LOGGER.info("T1Thread ended");
        }
    }

    private static class T1Runnable implements Runnable {
        private static final Logger LOGGER = LogManager.getLogger(T1Runnable.class);

        @Override
        public void run() {
            LOGGER.info("T1Runnable started");
        }
    }
}
