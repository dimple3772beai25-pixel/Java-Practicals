package practicals;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Labs 56-57: Build simple reports with Collectors. */
public class P19_CollectorsAnalytics {
    record Employee(String name, String department, double salary) { }
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Aman", "IT", 45000), new Employee("Riya", "HR", 52000),
                new Employee("Kabir", "IT", 61000), new Employee("Meera", "Sales", 39000),
                new Employee("Dev", "Sales", 47000));

        List<String> names = employees.stream().map(Employee::name).collect(Collectors.toList());
        Set<String> departments = employees.stream().map(Employee::department).collect(Collectors.toSet());
        String joinedNames = employees.stream().map(Employee::name).collect(Collectors.joining(", "));
        Map<String, List<Employee>> byDepartment = employees.stream().collect(Collectors.groupingBy(Employee::department));
        Map<Boolean, List<Employee>> salaryGroups = employees.stream().collect(Collectors.partitioningBy(e -> e.salary() >= 50000));
        Map<String, Long> headcount = employees.stream().collect(Collectors.groupingBy(Employee::department, Collectors.counting()));
        Double salarySummary = employees.stream().collect(Collectors.summarizingDouble(Employee::salary)).getAverage();

        System.out.println("Names: " + names);
        System.out.println("Departments: " + departments);
        System.out.println("Name report: " + joinedNames);
        System.out.println("Employees by department: " + byDepartment);
        System.out.println("Salary >= 50000: " + salaryGroups.get(true).size());
        System.out.println("Department headcount: " + headcount);
        System.out.println("Average salary: " + salarySummary);
        System.out.println("Salary summary: " + employees.stream().collect(Collectors.summarizingDouble(Employee::salary)));
    }
}
