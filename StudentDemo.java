class Student {
    String usn, name;
    double marks;

    Student(String usn, String name, double marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

class UG_Student extends Student {
    int ToS;
    double m1, m2, m3;

    UG_Student(String usn, String name, double marks,
              int ToS, double m1, double m2, double m3) {
        super(usn, name, marks);
        this.ToS = ToS;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    void display() {
        super.display();
        System.out.println("Total Semesters: " + ToS);
        System.out.println("Subject Marks: " + m1 + ", " + m2 + ", " + m3);
    }
}

class PG_Student extends Student {
    int ToS;
    double m1, m2, m3;

    PG_Student(String usn, String name, double marks,
              int ToS, double m1, double m2, double m3) {
        super(usn, name, marks);
        this.ToS = ToS;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    void display() {
        super.display();
        System.out.println("Total Semesters: " + ToS);
        System.out.println("Subject Marks: " + m1 + ", " + m2 + ", " + m3);
    }
}

class StudentDemo {
    public static void main(String[] args) {

        Student[] s = new Student[3];

        s[0] = new UG_Student("1MS01", "Rahul", 85, 8, 90, 80, 85);
        s[1] = new PG_Student("1MS02", "Anu", 90, 4, 88, 92, 90);
        s[2] = new UG_Student("1MS03", "Kiran", 78, 8, 75, 80, 79);

        for (int i = 0; i < 3; i++) {
            System.out.println("\nStudent " + (i + 1));
            s[i].display();
        }
    }
}