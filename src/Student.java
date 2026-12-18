public class Student {
    // Student attributes
    public int studentId;
    public String name;
    public String department;
    public double gpa;
    public int completedCredits;

    // Constructor
    public Student(int studentId, String name, String department, double gpa, int completedCredits){
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    // Getter methods to get information
    public int getStudentId(){
        return studentId;
    }

    public String getName(){
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }


}