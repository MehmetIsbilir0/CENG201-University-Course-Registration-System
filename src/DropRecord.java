public class DropRecord {
    // DropRecord attributes
    public int studentId;
    public String courseCode;
    public long dropTime;

    // Constructor
    public DropRecord(int studentId, String courseCode, long dropTime){
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    // Getter methods to get information
    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getDropTime() {
        return dropTime;
    }
}
