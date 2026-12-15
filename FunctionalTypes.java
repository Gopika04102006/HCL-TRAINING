
import java.util.function.*;
import java.util.Random;

public class FunctionalTypes {

    public static void main(String[] args) {

        String name = "Manideep";
        int age = 22;
        double price = 9000.00;

        // 1. PREDICATE - Takes input and returns boolean
        Predicate<Integer> p1 = (i) -> i > 18;

        if (p1.test(age)) {
            System.out.println("Age is above 18");
        }

        // 2. CONSUMER - Takes input but returns nothing
        Consumer<String> c1 = (s) -> System.out.println("Name: " + s);

        c1.accept(name);

        // 3. FUNCTION - Takes input and returns output
        Function<Double, Double> f1 = (d) -> d - (d * 0.10);

        System.out.println("Original Price: " + price);
        System.out.println("Discounted Price: " + f1.apply(price));

        // 4. SUPPLIER - Takes no input but returns output
        Supplier<Integer> s1 = () -> new Random().nextInt(9000) + 1000;

        System.out.println("OTP: " + s1.get());

    }
}
