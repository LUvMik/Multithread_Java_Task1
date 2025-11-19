package lt.esdc.mtsishchykau.task;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class Task4 {
    private static final Logger LOGGER = LogManager.getLogger(Task4.class);

    public static void main(String[] args) throws InterruptedException {
        List<List<String>> scripts = List.of(List.of("Alpha: opening connection", "Alpha: sending payload", "Alpha: closing connection"), List.of("Beta: preparing data", "Beta: persisting data", "Beta: notifying observers"), List.of("Gamma: checking cache", "Gamma: cache miss", "Gamma: querying DB", "Gamma: returning result"), List.of("Delta: downloading file", "Delta: verifying checksum", "Delta: cleanup"));

        List<Thread> workers = new ArrayList<>();
        for (List<String> script : scripts) {
            Thread worker = new Thread(() -> executeScript(script));
            workers.add(worker);
        }

        workers.forEach(Thread::start);
        for (Thread worker : workers) {
            worker.join();
        }
    }

    private static void executeScript(List<String> script) {
        for (String line : script) {
            LOGGER.info("{} -> {}", Thread.currentThread().getName(), line);
        }
    }
}
