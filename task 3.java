public class department {
    public static void main(String[] args) {

        String[] department = {"ECE", "CSE", "MECH", "EEE", "IT"};

        java.util.Arrays.sort(department);

        System.out.println("Departments in alphabetical order:");

        for (int i = 0; i < department.length; i++) {
            System.out.println(department[i]);
        }
    }
}