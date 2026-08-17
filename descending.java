import java.util.Arrays;

public class Department {
    public static void main(String[] args) {

        String[] department = {
            "ECE",
            "CSE",
            "MECH",
            "EEE",
            "IT"
        };

        Arrays.sort(department);

        System.out.println("Departments in alphabetical order:");

        for (int i = 0; i < department.length; i++) {
            System.out.println(department[i]);
        }
    }
}