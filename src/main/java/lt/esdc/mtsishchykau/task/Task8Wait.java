package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static java.lang.Thread.sleep;

public class Task8Wait {
    private static final long M = 2000;

    public static void main(String[] args) throws InterruptedException {
        Producer producer = new Producer();
        Thread producerThread = new Thread(producer);
        Thread consumer = new Thread(new Consumer(producer));
        producerThread.start();
        consumer.start();
        consumer.join();
        producerThread.interrupt();
    }

    private static final class Producer implements Runnable {
        private static final Logger LOGGER = LogManager.getLogger(Producer.class);

        private boolean flag = false;

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                synchronized (this) {
                    flag = !flag;
                    LOGGER.info("Producer: flag was changed, new state is {}", flag);
                    notifyAll();
                }

                try {
                    sleep(M);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        public synchronized void waitUntilFlagTrue() throws InterruptedException {
            if (!flag) {
                wait();
            }
        }
    }

    private static final class Consumer implements Runnable {
        private static final Logger LOGGER = LogManager.getLogger(Consumer.class);

        private static long K = 5000;
        private final Producer producer;

        public Consumer(Producer producer) {
            this.producer = producer;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    producer.waitUntilFlagTrue();

                    if (K <= 0) {
                        LOGGER.info("Consumer thread: k <= 0, end session");
                        return;
                    }

                    LOGGER.info("Consumer thread: k = {}", K);
                    sleep(M / 10);
                    K -= M / 10;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
