public class UniversitySystem {

    // University System attributes
    public StudentList studentList;
    public RegistrationQueue registrationQueue;
    public DropStack dropStack;

    // Constructor
    public UniversitySystem(){
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    // Add a student to the linked list
    public void addStudent(Student student){
        studentList.addStudent(student);
    }

    // Add a request to the queue
    public void addRegistrationRequest(RegistrationRequest request){
        registrationQueue.enqueue(request);
    }

    // Add a record to the stack
    public void addDropRecord(DropRecord record){
        dropStack.push(record);
    }

    // Process registration request
    public void processRegistrationRequest(){

        RegistrationRequest request = registrationQueue.dequeue();

        if (request == null){
            return;
        }

        // Print all data
        System.out.println("Processed request ->"
                + " Student ID: " + request.getStudentId()
                + " || Course Code: " + request.getCourseCode());

        // Find a student in the list
        System.out.println(studentList.findStudent(request.getStudentId()));
    }

    // Print all things
    public void printSystem(){
        System.out.println("=== Registered Students (Linked List) ===\n");
        studentList.printList();

        System.out.println("=== Remaining Registration Requests (Queue) ===");
        registrationQueue.printQueue();

        System.out.println("=== Dropped Courses (Stack) ===");
        dropStack.printStack();
    }

    // Sort students by their GPA and print
    public void printStudentsByGpa(){
        studentList.sortByGpa();
        studentList.printList();
    }

}
