package Streams;
import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String name;
    int id;
    String email;
    double salary;
    String department;
    String sector;

    Employee(String name, int id, String email, double salary,
             String department, String sector) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.salary = salary;
        this.department = department;
        this.sector = sector;
    }

    void display() {
        System.out.println(name + " | " + id + " | " + email
                + " | " + salary + " | " + department + " | " + sector);
    }
}

public class Stream{
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Rahul", 101, "rahul@gmail.com", 45000, "Development", "IT"));
        employees.add(new Employee("Priya", 102, "priya@gmail.com", 55000, "Testing", "IT"));
        employees.add(new Employee("Arun", 103, "arun@gmail.com", 60000, "Finance", "Non-IT"));
        employees.add(new Employee("Sneha", 104, "sneha@gmail.com", 50000, "Recruitment", "HR"));
        employees.add(new Employee("Kiran", 105, "kiran@gmail.com", 65000, "Support", "IT"));
        employees.add(new Employee("Divya", 106, "divya@gmail.com", 40000, "Marketing", "Non-IT"));
        employees.add(new Employee("Manoj", 107, "manoj@gmail.com", 70000, "Recruitment", "HR"));


        // 1. FILTER - Salary greater than 50000
        employees.stream()
                .filter(e -> e.salary > 50000)
                .forEach(Employee::display);


        // 2. MAP - Extract employee names
        employees.stream()
                .map(e -> e.name)
                .forEach(System.out::println);


        // 3. FLATMAP - Flatten nested lists
        List<List<String>> lists = Arrays.asList(
                Arrays.asList("IT", "HR"),
                Arrays.asList("Finance", "Testing")
        );

        lists.stream()
                .flatMap(list -> list.stream())
                .forEach(System.out::println);


        // 4. DISTINCT - Unique sectors
        employees.stream()
                .map(e -> e.sector)
                .distinct()
                .forEach(System.out::println);


        // 5. SORTED - Salary ascending
        employees.stream()
                .sorted(Comparator.comparingDouble(e -> e.salary))
                .forEach(Employee::display);


        // 6. SORTED - Salary descending
        employees.stream()
                .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
                .forEach(Employee::display);


        // 7. PEEK - Observe elements
        employees.stream()
                .peek(e -> System.out.println("Before filter: " + e.name))
                .filter(e -> e.salary > 50000)
                .peek(e -> System.out.println("After filter: " + e.name))
                .forEach(Employee::display);


        // 8. LIMIT - First 3 employees
        employees.stream()
                .limit(3)
                .forEach(Employee::display);


        // 9. SKIP - Skip first 2 employees
        employees.stream()
                .skip(2)
                .forEach(Employee::display);


        // 10. COUNT - Count employees
        long count = employees.stream().count();
        System.out.println("Employee Count: " + count);


        // 11. MIN - Lowest salary
        employees.stream()
                .min(Comparator.comparingDouble(e -> e.salary))
                .ifPresent(Employee::display);


        // 12. MAX - Highest salary
        employees.stream()
                .max(Comparator.comparingDouble(e -> e.salary))
                .ifPresent(Employee::display);


        // 13. REDUCE - Total salary
        double total = employees.stream()
                .map(e -> e.salary)
                .reduce(0.0, Double::sum);

        System.out.println("Total Salary: " + total);


        // 14. MAPTODouble - Calculate sum
        double sum = employees.stream()
                .mapToDouble(e -> e.salary)
                .sum();

        System.out.println("Salary Sum: " + sum);


        // 15. AVERAGE - Average salary
        double average = employees.stream()
                .mapToDouble(e -> e.salary)
                .average()
                .orElse(0.0);

        System.out.println("Average Salary: " + average);


        // 16. COLLECT - Store filtered employees in List
        List<Employee> filtered = employees.stream()
                .filter(e -> e.salary > 50000)
                .collect(Collectors.toList());

        filtered.forEach(Employee::display);


        // 17. GROUPINGBY - Group by sector
        Map<String, List<Employee>> grouped = employees.stream()
                .collect(Collectors.groupingBy(e -> e.sector));

        System.out.println(grouped);


        // 18. PARTITIONINGBY - Salary greater than 50000
        Map<Boolean, List<Employee>> partition = employees.stream()
                .collect(Collectors.partitioningBy(e -> e.salary > 50000));

        System.out.println(partition);


        // 19. ANYMATCH - Any employee belongs to HR?
        System.out.println(employees.stream()
                .anyMatch(e -> e.sector.equals("HR")));


        // 20. ALLMATCH - All salaries above 30000?
        System.out.println(employees.stream()
                .allMatch(e -> e.salary > 30000));


        // 21. NONEMATCH - No salary below 20000?
        System.out.println(employees.stream()
                .noneMatch(e -> e.salary < 20000));


        // 22. FINDFIRST - First employee
        employees.stream()
                .findFirst()
                .ifPresent(Employee::display);


        // 23. FINDANY - Any IT employee
        employees.stream()
                .filter(e -> e.sector.equals("IT"))
                .findAny()
                .ifPresent(Employee::display);


        
        

    }
}
