package Threads;
/*
Thread is a class that represents a thread of execution in a program. It is part of the java.lang package and provides methods for creating and managing threads. Threads allow for concurrent execution of code, enabling multitasking and improving performance in applications.
*/
import java.lang.Thread;

import java.lang.Runnable;

public class Thread {
    public static void main(String[] args) {
        // Create a new thread by extending the Thread class
        MyThread thread1 = new MyThread();
        thread1.start(); // Start the thread

        // Create a new thread by implementing the Runnable interface
        Thread thread2 = new Thread(new MyRunnable());
        thread2.start(); // Start the thread


        Thread t=Thread.currentThread();
        System.out.println("Current thread: " + t.getName());
        System.out.println("Current thread priority: " + t.getPriority());
        System.out.println("Current thread state: " + t.getState());
        System.out.println("Current thread is alive: " + t.isAlive());
        System.out.println("Current thread is daemon: " + t.isDaemon());// Check if the current thread is a daemon thread,means that it is a background thread that does not prevent the JVM from exiting when all user threads have finished executing.
        

        /*Thread class provides several methods to get information about the current thread, such as its name, priority, state, and whether it is alive or a daemon thread. These methods can be useful for debugging and monitoring the behavior of threads in a program.
        priority 1:low Priority, 5: normal priority, 10: high priority
        1: getName(): Returns the name of the thread.
        2: getPriority(): Returns the priority of the thread.
        3: getState(): Returns the state of the thread (e.g., NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED).
        4: isAlive(): Returns true if the thread is alive (i.e., it has been started and has not yet terminated), false otherwise.
        5: isDaemon(): Returns true if the thread is a daemon thread, false otherwise.
         A daemon thread is a background thread that does not prevent the JVM from exiting when all user threads have finished executing.
        6:setPriority(int priority): Sets the priority of the thread.
        but does not guarantee that the thread will be scheduled according to its priority.
         The priority value must be between Thread.MIN_PRIORITY (1) and Thread.MAX_PRIORITY (10).
        */ 
            


        
    }
    
}
