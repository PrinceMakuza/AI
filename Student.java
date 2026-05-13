public class Student {
    private String name;
    private double marks;
    private String grade;
    private String status;

    public Student(String name, double marks, String grade, String status) {
        this.name = name;
        this.marks = marks;
        this.grade = grade;
        this.status = status;
    }

    public String getName()   { return name; }
    public double getMarks()  { return marks; }
    public String getGrade()  { return grade; }
    public String getStatus() { return status; }
}
