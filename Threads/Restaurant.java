package Threads;
class Restaurant {
    public static void main(String[] args) throws InterruptedException {

        Thread waiter = new Thread(() -> {
            System.out.println("Waiter is taking orders");
        });

        Thread chef = new Thread(() -> {
            System.out.println("Chef is preparing food");
        });

        Thread cashier = new Thread(() -> {
            System.out.println("Cashier is generating bills");
        });

        Thread delivery = new Thread(() -> {
            System.out.println("Delivery person is delivering food");
        });

        waiter.start();
        waiter.join();

        chef.start();
        chef.join();

        cashier.start();
        cashier.join();

        delivery.start();
        delivery.join();

        /* so the output is now deterministic 
        output no matter how many times we run the program
        Waiter is taking orders
Chef is preparing food
Cashier is generating bills
Delivery person is delivering food*/
}
}
/* without join() method the output is non-deterministic and can vary each time we run the program, for example:
1st output:
Chef is preparing food
Waiter is taking orders
Cashier is generating bills
Delivery person is delivering food
2nd output:

Chef is preparing food
Waiter is taking orders
Delivery person is delivering food
Cashier is generating bills
         */
/* so the output is non-deterministic now to resolve this we can use join() method ,where the main thread waits for the other threads to complete */
    


