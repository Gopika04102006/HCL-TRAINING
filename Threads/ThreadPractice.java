package Threads;
public class ThreadPractice {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Thread 1 is running");
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread 2 is running");
        });

        t1.setPriority(3);
        t2.setPriority(8);

        t1.start();
        t2.start();
/* output:
Thread 1 is running
Thread 2 is running
 */




    }
}