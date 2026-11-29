
package Staff;

public class Staff {

    String staffId, staffName, designation, subjects;

    public void setDetails(String id, String name,
                           String designation, String subjects) {

        this.staffId = id;
        this.staffName = name;
        this.designation = designation;
        this.subjects = subjects;
    }

    public void display() {

        System.out.println("\n--- STAFF DETAILS ---");
        System.out.println("Staff ID: " + staffId);
        System.out.println("Staff Name: " + staffName);
        System.out.println("Designation: " + designation);
        System.out.println("Subjects Handled: " + subjects);
    }
}
