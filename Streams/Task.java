package Streams;

import java.util.*;
import java.util.stream.Collectors;

public class Task {

    static class Orders {
        int orderId;
        String CusName;
        String proName;
        String category;
        String status;
        String city;
        double orderAmount;

        Orders(int orderId, String CusName, String proName,
               String category, String status, String city,
               double orderAmount) {
            this.orderId = orderId;
            this.CusName = CusName;
            this.proName = proName;
            this.category = category;
            this.status = status;
            this.city = city;
            this.orderAmount = orderAmount;
        }

        public String toString() {
            return orderId + " " + CusName + " " + proName
                    + " " + category + " " + status
                    + " " + city + " " + orderAmount;
        }
    }

    public static void main(String[] args) {

        ArrayList<Orders> orders = new ArrayList<>();

        orders.add(new Orders(1, "John", "Laptop", "Electronics", "Delivered", "New York", 1200));
        orders.add(new Orders(2, "Alice", "Shoes", "Fashion", "Shipped", "Los Angeles", 80));
        orders.add(new Orders(3, "Bob", "Smartphone", "Electronics", "Pending", "Chicago", 900));
        orders.add(new Orders(4, "Eve", "Watch", "Fashion", "Delivered", "Houston", 150));
        orders.add(new Orders(5, "Charlie", "Headphones", "Electronics", "Shipped", "Phoenix", 200));
        orders.add(new Orders(6, "David", "Jacket", "Fashion", "Pending", "Philadelphia", 120));
        orders.add(new Orders(7, "Frank", "Tablet", "Electronics", "Delivered", "San Antonio", 400));
        orders.add(new Orders(8, "Grace", "Dress", "Fashion", "Shipped", "San Diego", 90));
        orders.add(new Orders(9, "Hannah", "Camera", "Electronics", "Pending", "Dallas", 600));
        orders.add(new Orders(10, "Ian", "Sneakers", "Fashion", "Delivered", "San Jose", 110));

        // 1. Filter based on status
        orders.stream()
        .filter(o -> o.status.equals("Delivered"))
        .forEach(System.out::println);

        // 2. Filter based on amount
        orders.stream()
        .filter(o -> o.orderAmount > 500)
        .forEach(System.out::println);

        // 3. Sort ascending
        orders.stream()
        .sorted(Comparator.comparingDouble(o -> o.orderAmount))
        .forEach(System.out::println);

        // 4. Sort descending
        orders.stream()
        .sorted(Comparator.comparingDouble((Orders o) -> o.orderAmount).reversed())
        .forEach(System.out::println);

        // 5. Highest order amount
        Orders max = orders.stream()
        .max(Comparator.comparingDouble(o -> o.orderAmount))
        .orElse(null);

        System.out.println("Highest: " + max);

        // 6. Lowest order amount
        Orders min = orders.stream()
        .min(Comparator.comparingDouble(o -> o.orderAmount))
        .orElse(null);

        System.out.println("Lowest: " + min);

        // 7. Total sales
        double total = orders.stream()
        .mapToDouble(o -> o.orderAmount)
        .sum();

        System.out.println("Total Sales: " + total);

        // 8. Count orders
        long count = orders.stream().count();

        System.out.println("Total Orders: " + count);

        // 9. Group by category
        Map<String, List<Orders>> categoryGroup = orders.stream()
        .collect(Collectors.groupingBy(o -> o.category));

        System.out.println(categoryGroup);

        // 10. Group by city
        Map<String, List<Orders>> cityGroup = orders.stream()
        .collect(Collectors.groupingBy(o -> o.city));

        System.out.println(cityGroup);

        // 11. Group by category and city
        Map<String, Map<String, List<Orders>>> grouped = orders.stream()
        .collect(Collectors.groupingBy(o -> o.category,
                Collectors.groupingBy(o -> o.city)));

        System.out.println(grouped);

        // 12. Average order amount
        double average = orders.stream()
        .mapToDouble(o -> o.orderAmount)
        .average()
        .orElse(0.0);

        System.out.println("Average: " + average);
    }
}
