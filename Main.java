import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student Grade Processing System ===");
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addStudent();   break;
                case "2": viewResults();  break;
                case "3":
                    System.out.println("Exiting. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please enter 1, 2, or 3.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add Student Marks");
        System.out.println("2. View Results");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addStudent() {
        String name = promptName();
        if (name == null) return;

        Double marks = promptMarks();
        if (marks == null) return;

        String grade  = GradeCalculator.calculateGrade(marks);
        String status = GradeCalculator.determineStatus(marks);
        students.add(new Student(name, marks, grade, status));

        System.out.printf("Student added — Grade: %s | Status: %s%n", grade, status);
    }

    private static String promptName() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Student name is required.");
            return null;
        }
        return name;
    }

    private static Double promptMarks() {
        System.out.print("Enter student marks: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            System.out.println("Error: Marks are required.");
            return null;
        }
        try {
            double marks = Double.parseDouble(input);
            if (marks < 0 || marks > 100) {
                System.out.println("Error: Enter valid marks between 0 and 100.");
                return null;
            }
            return marks;
        } catch (NumberFormatException e) {
            System.out.println("Error: Enter valid marks between 0 and 100.");
            return null;
        }
    }

    private static void viewResults() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Student Results ---");
        System.out.printf("%-25s %-8s %-8s %-6s%n", "Name", "Marks", "Grade", "Status");
        System.out.println("-".repeat(50));
        for (Student s : students) {
            System.out.printf("%-25s %-8.1f %-8s %-6s%n",
                    s.getName(), s.getMarks(), s.getGrade(), s.getStatus());
        }
        System.out.println("-".repeat(50));
        System.out.printf("Total Marks : %.1f%n", GradeCalculator.calculateTotal(students));
        System.out.printf("Average     : %.2f%n", GradeCalculator.calculateAverage(students));
    }
}
