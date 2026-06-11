import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private int nextId = 1;

    public void addStudent(String name, int age, String course, double marks) {
        students.add(new Student(nextId++, name, age, course, marks));
        System.out.println("✅ Student added successfully!");
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        printHeader();
        for (Student s : students) {
            System.out.println(s);
        }
        printFooter();
    }

    public void searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                printHeader();
                System.out.println(s);
                printFooter();
                return;
            }
        }
        System.out.println("❌ Student with ID " + id + " not found.");
    }

    public void searchByName(String name) {
        boolean found = false;
        printHeader();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println(s);
                found = true;
            }
        }
        printFooter();
        if (!found) System.out.println("❌ No student found with name: " + name);
    }

    public void updateStudent(int id, String name, int age, String course, double marks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(name);
                s.setAge(age);
                s.setCourse(course);
                s.setMarks(marks);
                System.out.println("✅ Student updated successfully!");
                return;
            }
        }
        System.out.println("❌ Student with ID " + id + " not found.");
    }

    public void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) System.out.println("✅ Student deleted successfully!");
        else System.out.println("❌ Student with ID " + id + " not found.");
    }

    public void showToppers() {
        System.out.println("\n🏆 Students with marks above 75:");
        printHeader();
        students.stream()
                .filter(s -> s.getMarks() >= 75)
                .forEach(System.out::println);
        printFooter();
    }

    private void printHeader() {
        System.out.println("+------+----------------------+------+-----------------+--------+");
        System.out.println("| ID   | Name                 | Age  | Course          | Marks  |");
        System.out.println("+------+----------------------+------+-----------------+--------+");
    }

    private void printFooter() {
        System.out.println("+------+----------------------+------+-----------------+--------+");
    }
}
