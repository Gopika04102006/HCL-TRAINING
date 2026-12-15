import java.time.*;
public class Datetime {
    public static void main(String[] args){

        LocalDate d=LocalDate.now();
        System.out.println(d);
        System.out.println(d.getYear());
        System.out.println(d.getMonth());// return the month name
        System.out.println(d.getMonthValue());// return the month number
        System.out.println(d.getDayOfMonth());// return the day of month
        System.out.println(d.getDayOfWeek());// return the day of week name


//LocalTime is a class that represents a time without a date. It is part of the java.time package introduced in Java 8. LocalTime can be used to represent a specific time of day, such as 10:30 AM or 3:45 PM, without any reference to a particular date or time zone.

        LocalTime t=LocalTime.now();
        System.out.println(t);
        System.out.println(t.getHour());
        System.out.println(t.getMinute());
        System.out.println(t.getSecond());
        // LocalDateTime is a class that represents a date and time without a time zone. It is part of the java.time package introduced in Java 8. LocalDateTime combines the functionality of LocalDate and LocalTime, allowing you to work with both date and time information together.
        //no of argurments in LocalDateTime.of() method is 6: year, month, day, hour, minute, second ,however, the second argument can be either an int representing the month (1-12) or a Month enum value (e.g., Month.JANUARY, Month.FEBRUARY, etc.).
        //optional s
        LocalDateTime dt=LocalDateTime.now();
        LocalDateTime dt1=LocalDateTime.of(2023, 6, 15, 10, 45);
        System.out.println(dt1);
        System.out.println(dt);                 

    }
    
}
