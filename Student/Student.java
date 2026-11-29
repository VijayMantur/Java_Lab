
package Student;

public class Student {

    String usn, dept;
    double g1, g2, g3, sgpa;

    public void setDetails(String usn, String dept,
                           double g1, double g2,
                           double g3, double sgpa) {

        this.usn = usn;
        this.dept = dept;
        this.g1 = g1;
        this.g2 = g2;
        this.g3 = g3;
        this.sgpa = sgpa;
    }

    public void display() {

        System.out.println("\n--- STUDENT DETAILS ---");
        System.out.println("USN: " + usn);
        System.out.println("Department: " + dept);
        System.out.println("Subject 1 Grade: " + g1);
        System.out.println("Subject 2 Grade: " + g2);
        System.out.println("Subject 3 Grade: " + g3);
        System.out.println("SGPA: " + sgpa);
    }
}
