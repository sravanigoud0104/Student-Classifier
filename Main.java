import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM         ");
        System.out.println("========================================");

        // Add some sample data
        manager.addStudent("Alice Johnson", 20, "Computer Science", 88.5);
        manager.addStudent("Bob Smith", 21, "Mathematics", 72.0);
        manager.addStudent("Clara Perez", 19, "Physics", 91.0);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> manager.displayAll();
                case 3 -> {
                    int id = getInt("Enter Student ID to search: ");
                    manager.searchById(id);
                }
                case 4 -> {
                    String name = getString("Enter Student Name to search: ");
                    manager.searchByName(name);
                }
                case 5 -> updateStudent();
                case 6 -> {
                    int id = getInt("Enter Student ID to delete: ");
                    manager.deleteStudent(id);
                }
                case 7 -> manager.showToppers();
                case 8 -> {
                    System.out.println("Goodbye! 👋");
                    running = false;
                }
                default -> System.out.println("❌ Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search by ID");
        System.out.println("4. Search by Name");
        System.out.println("5. Update Student");
        System.out.println("6. Delete Student");
        System.out.println("7. Show Toppers (marks >= 75)");
        System.out.println("8. Exit");
    }

    static void addStudent() {
        String name = getString("Enter Name: ");
        int age = getInt("Enter Age: ");
        String course = getString("Enter Course: ");
        double marks = getDouble("Enter Marks: ");
        manager.addStudent(name, age, course, marks);
    }

    static void updateStudent() {
        int id = getInt("Enter Student ID to update: ");
        String name = getString("Enter New Name: ");
        int age = getInt("Enter New Age: ");
        String course = getString("Enter New Course: ");
        double marks = getDouble("Enter New Marks: ");
        manager.updateStudent(id, name, age, course, marks);
    }

    static String getString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static int getInt(String prompt) {
        System.out.print(prompt);
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    static double getDouble(String prompt) {
        System.out.print(prompt);
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }
}
