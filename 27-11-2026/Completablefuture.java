import java.util.concurrent.CompletableFuture;
/*RunAsync means  */
public class Completablefuture {
    public static void main(String[] args) {
        System.out.println("Main thread is running");
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            System.out.println("RunAsync is running");
        });
System.out.println("Main thread is still running");
        future.join(); // Wait for the async task to complete
        
    }
}