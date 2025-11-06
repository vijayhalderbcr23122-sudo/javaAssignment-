class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void displayDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo);
    }
}

class BCAStudent extends Student {
    int semester;

    BCAStudent(String name, int rollNo, int semester) {
        super(name, rollNo);
        this.semester = semester;
    }

    void displayDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Semester: " + semester);
    }
}

public class CoreJavaConcept {
    public static void main(String[] args) {
        String vijay_data = "BCA Student Data";
        System.out.println("=== " + vijay_data + " ===");

        BCAStudent[] students = new BCAStudent[3];

        try {
            students[0] = new BCAStudent("Riya", 101, 1);
            students[1] = new BCAStudent("Aman", 102, 2);
            students[2] = new BCAStudent("Sneha", 103, 3);

            for (int i = 0; i < students.length; i++) {
                students[i].displayDetails();
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Tried to access invalid array index!");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e);
        }

        System.out.println("Program completed successfully.");
    }
}