import java.util.*;
import java.util.stream.*;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        // filter()
        System.out.println("\n1. FILTER");
        employees.stream()
                 .filter(e -> e.salary > 40000)
                 .forEach(System.out::println);

        // map()
        System.out.println("\n2. MAP");
        employees.stream()
                 .map(e -> e.name)
                 .forEach(System.out::println);

        // sorted()
        System.out.println("\n3. SORTED");
        employees.stream()
                 .sorted(Comparator.comparingDouble(e -> e.salary))
                 .forEach(System.out::println);

        // distinct()
        System.out.println("\n4. DISTINCT DEPARTMENTS");
        employees.stream()
                 .map(e -> e.department)
                 .distinct()
                 .forEach(System.out::println);

        // skip()
        System.out.println("\n6. SKIP");
        employees.stream()
                 .skip(2)
                 .forEach(System.out::println);

        // flatmap()
        System.out.println("\n8. FLATMAP");
        List<List<String>> departments = Arrays.asList(
            Arrays.asList("IT", "HR"),
            Arrays.asList("Finance", "Testing")
        );

        // dropwhile()
        System.out.println("\n10. DROPWHILE");
        employees.stream()
                 .dropWhile(e -> e.id < 4)
                 .forEach(System.out::println);

        double totalsalary = employees.stream()
            .map(e -> e.salary)
            .reduce(0.0, (a, b) -> a + b);

        System.out.println(totalsalary);

        boolean result = employees.stream()
            .allMatch(e -> e.salary > 6000);
        System.out.println(result);

        long count = employees.stream()
            .filter(e -> e.salary > 40000)
            .count();

        System.out.println(count);
    }
}
