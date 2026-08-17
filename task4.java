import java.util.*;

class Main {
    String department;
    int salary;

    Employee(String department, int salary) {
        this.department = department;
        this.salary = salary;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("HR", 30000));
        employees.add(new Employee("IT", 50000));
        employees.add(new Employee("HR", 45000));
        employees.add(new Employee("IT", 40000));
        employees.add(new Employee("Finance", 60000));

        employees.sort(
            Comparator.comparing((Employee e) -> e.department)
                      .thenComparing(Comparator.comparingInt((Employee e) -> e.salary).reversed())
        );

        for (Employee e : employees) {
            System.out.println(e.department + " " + e.salary);
        }
    }
}