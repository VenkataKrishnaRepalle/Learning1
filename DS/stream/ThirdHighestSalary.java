package stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String dept;
    private int salary;

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public String getDept() {
        return dept;
    }

    public Employee(String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }
}

public class ThirdHighestSalary {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Venkata Krishna Repalle", "IT", 50000);
        Employee emp2 = new Employee("John Doe", "HR", 60000);
        Employee emp3 = new Employee("Jane Smith", "Finance", 70000);
        Employee emp4 = new Employee("Alice Johnson", "IT", 80000);

        List<Employee> employees = Arrays.asList(emp1, emp2, emp3, emp4);

        employees.stream()
                .sorted((empA, empB) -> Integer.compare(empB.getSalary(), empA.getSalary()))
                .skip(2)
                .findFirst()
                .ifPresent(employee -> System.out.println("Third Highest Salary: " + employee.getSalary()));

        // Find department with highest number of employees
        employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(entry -> System.out.println("Department with highest number of employees: " + entry.getKey() + " (" + entry.getValue() + ")"));

        Map.Entry<String, Long> maxDeptEntry = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
        if (maxDeptEntry != null) {
            String maxDept = maxDeptEntry.getKey();
            System.out.println("Department with highest number of employees: " + maxDept + " (" + maxDeptEntry.getValue() + ")");
            System.out.println("Employees in department " + maxDept + ":");
            employees.stream()
                    .filter(e -> e.getDept().equals(maxDept))
                    .sorted((e1, e2) -> Integer.compare(e2.getSalary(), e1.getSalary()))
                    .forEach(e -> System.out.println(e.getName() + " - " + e.getDept() + " - " + e.getSalary()));
        }
    }
}
