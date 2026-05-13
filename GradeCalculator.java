public class GradeCalculator {

    public static String calculateGrade(double marks) {
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    public static String determineStatus(double marks) {
        return marks >= 50 ? "PASS" : "FAIL";
    }

    public static double calculateAverage(java.util.List<Student> students) {
        if (students.isEmpty()) return 0;
        double total = students.stream().mapToDouble(Student::getMarks).sum();
        return total / students.size();
    }

    public static double calculateTotal(java.util.List<Student> students) {
        return students.stream().mapToDouble(Student::getMarks).sum();
    }
}
