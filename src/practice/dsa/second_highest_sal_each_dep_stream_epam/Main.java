package practice.dsa.second_highest_sal_each_dep_stream_epam;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Amit", "IT", 90000),
                new Employee("Rahul", "IT", 80000),
                new Employee("Neha", "IT", 70000),
                new Employee("Priya", "HR", 75000),
                new Employee("Ravi", "HR", 65000),
                new Employee("Ankit", "HR", 60000),
                new Employee("John", "Finance", 100000),
                new Employee("David", "Finance", 90000)
        );

       var res= employees.stream().collect(Collectors.groupingBy(emp -> emp.dep(), Collectors.collectingAndThen(Collectors.toList(), list -> list.stream().sorted(Comparator.comparing(Employee::salary).reversed()).skip(1).findFirst().orElse(null))));
        System.out.println(res);

    }
}
