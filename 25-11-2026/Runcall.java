/*  worker threads  */
import java.util.concurrent.Callable;
public class Runcall {
     public static void main(String[] args) {
        Runnable r = () -> {
            @Override
            public void run() {
                System.out.println("Thread is running");
            }
        };
        Callable<Integer> c = () -> {
            @Override
            public Integer call() throws Exception {
                System.out.println("Callable is running");
                return 123;
            }
        };
}
}