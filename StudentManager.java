import java.util.ArrayList;
import java.util.Stack;
import java.util.Scanner;
import java.util.LinkedList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();
    Stack<Student> deletedStudents = new Stack<>();
    LinkedList<String> history = new LinkedList<>();
    Scanner input = new Scanner(System.in);

public void addStudent() {

    System.out.print("Enter Student ID: ");
    int id = input.nextInt();
    input.nextLine();

    // Check Duplicate ID
    for (Student s : students) {
        if (s.id == id) {
            System.out.println("Error: Student ID already exists!");
            return;
        }
    }

    System.out.print("Enter Name: ");
    String name = input.nextLine();

    System.out.print("Enter Age: ");
    int age = input.nextInt();
    input.nextLine();

    System.out.print("Enter Department: ");
    String department = input.nextLine();

    System.out.print("Enter GPA: ");
    double gpa = input.nextDouble();

    Student student = new Student(id, name, age, department, gpa);

    students.add(student);
    history.add("Added Student ID : " + id);

    System.out.println("Student Added Successfully.");
}


public void viewStudents() {

    if (students.isEmpty()) {
        System.out.println("No Students Found.");
        return;
    }

    System.out.println("===== Student List =====");

    for (Student s : students) {
        System.out.println("---------------------");
        System.out.println(s);
    }

    System.out.println("\n===== Operation History =====");

    if (history.isEmpty()) {
        System.out.println("No History Available.");
    } else {
        for (String h : history) {
            System.out.println(h);
        }
    }
}


public void searchStudent() {

    System.out.print("Enter Student ID: ");
    int id = input.nextInt();

    for (Student s : students) {

        if (s.id == id) {
            System.out.println("Student Found");
            System.out.println(s);
            return;
        }
    }

    System.out.println("Student Not Found.");
}

public void updateStudent() {

    System.out.print("Enter Student ID to Update: ");
    int id = input.nextInt();
    input.nextLine();

    for (Student s : students) {

        if (s.id == id) {

            System.out.print("Enter New Name: ");
            s.name = input.nextLine();

            System.out.print("Enter New Age: ");
            s.age = input.nextInt();
            input.nextLine();

            System.out.print("Enter New Department: ");
            s.department = input.nextLine();

            System.out.print("Enter New GPA: ");
            s.gpa = input.nextDouble();

            history.add("Updated Student ID : " + id);

            System.out.println("Student Updated Successfully.");
            return;
        }
    }

    System.out.println("Student Not Found.");
}

public void deleteStudent() {

    System.out.print("Enter Student ID to Delete: ");
    int id = input.nextInt();

    for (int i = 0; i < students.size(); i++) {

        if (students.get(i).id == id) {

            deletedStudents.push(students.get(i));

            students.remove(i);

            history.add("Deleted Student ID : " + id);
            System.out.println("Student Deleted Successfully.");
            return;
        }
    }

    System.out.println("Student Not Found.");
}

public void sortStudents() {

    for (int i = 0; i < students.size() - 1; i++) {

        for (int j = 0; j < students.size() - i - 1; j++) {

            if (students.get(j).name.compareToIgnoreCase(students.get(j + 1).name) > 0) {

                Student temp = students.get(j);
                students.set(j, students.get(j + 1));
                students.set(j + 1, temp);

            }
        }
    }

    System.out.println("Students Sorted Successfully.");
}

public void undoDelete() {

    if (deletedStudents.isEmpty()) {

        System.out.println("No Deleted Student Found.");
        return;
    }

    Student s = deletedStudents.pop();

    students.add(s);
    history.add("Restored Student ID : " + s.id);

    System.out.println("Last Deleted Student Restored Successfully.");
}

}
