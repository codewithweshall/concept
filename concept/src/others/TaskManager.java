package others;
import java.util.concurrent.*;

public class TaskManager {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 5; i++) {
            final int id = i;
            executor.submit(() -> {
                try {
                    System.out.println("Task " + id + " started.");
                    Thread.sleep(4000);
                    System.out.println("Task " + id + " completed.");
                } catch (InterruptedException e) {
                    System.out.println("Task " + id + " was interrupted.");
                }
            });
        }

        Thread.sleep(3000); // Let some tasks run
        System.out.println("Initiating shutdown...");
        executor.shutdown();

        if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
            System.out.println("Forcing shutdown...");
            executor.shutdownNow();
        }

        System.out.println("Shutdown complete.");
    }
}