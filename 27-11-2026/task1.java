
import java.util.concurrent.CompletableFuture;
public class task1 {
    public static void main(String[] args) {
        CompletableFuture<Double> foodprice=CompletableFuture.supplyAsync(() -> {
            return 100.0; 
        });
        CompletableFuture<Double> taxedPrice = foodprice.thenApplyAsync((price) -> {
            price = price + (price * 0.10); // Adding 10% tax
            return price;
        });
                //System.out.println(taxedPrice.join()); // Wait for the async task to complete and print the result  

        CompletableFuture<Void>displayPrice = taxedPrice.thenAcceptAsync((price) -> {
            System.out.println("Total price after tax: " + price);
        });
//displayPrice.join(); // Wait for the async task to complete
CompletableFuture<Double> deliverycharge=CompletableFuture.supplyAsync(() -> {
            return 20.0; 
        });

/* .thenCombine() method is used to combine the results of two independent CompletableFutures. It takes two arguments: the second CompletableFuture and a BiFunction that defines how to combine the results of the two futures. In this case, we are adding the taxed price and the delivery charge to get the total price.
  */
        CompletableFuture<Double> totalPrice = taxedPrice.thenCombine(deliverycharge, (food, delivery) -> {
            return food + delivery;
        });

      //  System.out.println(totalPrice.join()); 

        /*.thenCompose() */
        CompletableFuture<Double> totalPriceCompose = taxedPrice.thenCompose((foodPrice) -> {
            return deliverycharge.thenApply((deliveryCharge) -> {
                return foodPrice + deliveryCharge;
            });
        });
        System.out.println(totalPriceCompose.join()); 
        // Wait for the async task to complete and print the result
    }
}
