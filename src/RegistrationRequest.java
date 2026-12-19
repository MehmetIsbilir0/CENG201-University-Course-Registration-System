public class RegistrationRequest {
    // RegistrationRequest attributes
    public int studentId;
    public String courseCode;
    public long requestTime;

    // Constructor
    public RegistrationRequest(int studentId, String courseCode, long requestTime){
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    // Getter methods to get information
    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }
}
