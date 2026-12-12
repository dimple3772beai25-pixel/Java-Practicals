package practicals;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

/** Labs 50-51: Compare anonymous classes and lambdas; use common functional interfaces. */
public class P17_LambdaFunctionalInterfaces {
    record Employee(String name, String department, double salary) { }
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Aman", "IT", 45000), new Employee("Riya", "HR", 52000),
                new Employee("Kabir", "IT", 61000)));

        employees.sort(new Comparator<Employee>() { // Traditional anonymous class
            @Override public int compare(Employee first, Employee second) {
                return Double.compare(first.salary(), second.salary());
            }
        });
        System.out.println("Sorted using anonymous Comparator:");
        employees.forEach(System.out::println);

        employees.sort((first, second) -> Double.compare(second.salary(), first.salary())); // Lambda Comparator
        List<String> employeeLabels = employees.stream()
                .map(employee -> employee.name() + " - " + employee.department()).toList();
        System.out.println("\nTransformed employee labels: " + employeeLabels);
        Predicate<Employee> highEarner = employee -> employee.salary() >= 50000;
        Consumer<Employee> display = employee -> System.out.println(employee.name() + " earns " + employee.salary());
        Supplier<Employee> sampleEmployee = () -> new Employee("Meera", "Design", 48000);
        System.out.println("\nEmployees earning at least 50000:");
        employees.stream().filter(highEarner).forEach(display);
        System.out.println("\nSupplier example: " + sampleEmployee.get());
    }
}
