import java.util.*;
import java.util.Optional;
public class OptionalPractice {
    public static void main(String[] args){
        //Optional is a container object which may or may not contain a non-null value. If a value is present, isPresent() will return true and get() will return the value.
        Optional<Integer> n= Optional.of(1);
        System.out.println(n.isPresent());
        System.out.println(n.get());

        //Optional<Integer> n1= Optional.of(null); // this will throw NullPointerException
        //Optiona.emty() is used to create an empty Optional instance.
        Optional<Integer> n1= Optional.empty();
        System.out.println(n1.isPresent());
        System.out.println(n.isEmpty());
        System.out.println(n1.orElse(1234));



        //optional.ofNullable() is used to create an Optional instance with a specified value, which may be null.
        Optional<Integer> n2= Optional.ofNullable(null);
        Optional<Integer> n3= Optional.ofNullable(1234);
        System.out.println(n2.isPresent());
        System.out.println(n2.ifPresent(s -> System.out.println(s))); // this will not print anything
        System.out.println(n2.get()); // this will throw NoSuchElementException
        System.out.println(n3.isPresent());
        System.out.println(n3.ifPresent(s -> System.out.println(s))); // this will print 1234


    }
}
