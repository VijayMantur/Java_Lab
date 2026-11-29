
import java.util.Scanner;
import Student.Student;
import Staff.Staff;

public class MainDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();
        Staff st = new Staff();

        System.out.println("--- ENTER STUDENT DETAILS ---");

        System.out.print("Enter USN: ");
        String usn = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Subject 1 Grade: ");
        double g1 = sc.nextDouble();

        System.out.print("Enter Subject 2 Grade: ");
        double g2 = sc.nextDouble();

        System.out.print("Enter Subject 3 Grade: ");
        double g3 = sc.nextDouble();

        System.out.print("Enter SGPA: ");
        double sgpa = sc.nextDouble();
        sc.nextLine();

        s.setDetails(usn, dept, g1, g2, g3, sgpa);

        System.out.println("\n--- ENTER STAFF DETAILS ---");

        System.out.print("Enter Staff ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Staff Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Designation: ");
        String designation = sc.nextLine();

        System.out.print("Enter Subjects Handled: ");
        String subjects = sc.nextLine();

        st.setDetails(id, name, designation, subjects);

        s.display();
        st.display();

        sc.close();
    }
}
