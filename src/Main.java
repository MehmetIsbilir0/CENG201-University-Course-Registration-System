public class Main {
    public static void main(String[] args){

        System.out.println("=================================================================");
        System.out.println("              UNIVERSITY COURSE REGISTRATION SYSTEM              ");
        System.out.println("=================================================================\n");

        System.out.println("========= Task 1: Student List =========\n");

        StudentList studentList = new StudentList();

        // Add 5 students
        studentList.addStudent(new Student(240446030, "Sıla Özdemir","Software", 2.44, 60));
        studentList.addStudent(new Student(240446036, "Ceren Göktürk","Software", 3.64, 62));
        studentList.addStudent(new Student(240446025, "Bora Demir","Software", 1.55, 45));
        studentList.addStudent(new Student(240446042, "Umut Turhan","Software", 2.32, 30));
        studentList.addStudent(new Student(240446013, "Yağmur Kaya","Software", 2.86, 90));

        System.out.println("====== Before Deleting ======");
        studentList.printList();

        // Delete a student
        studentList.removeStudent(240446025);

        // Find a student by ID
        System.out.println(studentList.findStudent(240446042));

        System.out.println("====== After Deleting ======");
        studentList.printList();


        System.out.println("========= Task 2: Course Registration Queue =========\n");

        RegistrationQueue registrationQueue = new RegistrationQueue();

        // Add 8 requests
        registrationQueue.enqueue(new RegistrationRequest(240444045, "CENG201", 1001));
        registrationQueue.enqueue(new RegistrationRequest(240446052, "CENG204", 1002));
        registrationQueue.enqueue(new RegistrationRequest(240444020, "MATH101", 1003));
        registrationQueue.enqueue(new RegistrationRequest(240446030, "PHYS102", 1004));
        registrationQueue.enqueue(new RegistrationRequest(240446036, "SENG203", 1005));
        registrationQueue.enqueue(new RegistrationRequest(240446025, "CENG210", 1006));
        registrationQueue.enqueue(new RegistrationRequest(240446042, "MATH205", 1007));
        registrationQueue.enqueue(new RegistrationRequest(240446013, "SENG212", 1008));

        System.out.print("====== Before Dequeuing ======");
        registrationQueue.printQueue();
        // Size of queue
        System.out.println("Size: " + registrationQueue.size() + "\n");

        // Delete requests
        registrationQueue.dequeue();
        registrationQueue.dequeue();
        registrationQueue.dequeue();

        System.out.print("====== After Dequeuing ======");
        registrationQueue.printQueue();
        // Size of queue
        System.out.println("Size: " + registrationQueue.size() + "\n");


        System.out.println("========= Task 3: Course Drop Stack  =========\n");

        DropStack dropStack = new DropStack();

        // Add 5 record
        dropStack.push(new DropRecord(240446030, "PHYS102", 1004));
        dropStack.push(new DropRecord(240446036, "SENG203", 1005));
        dropStack.push(new DropRecord(240446025, "CENG210", 1006));
        dropStack.push(new DropRecord(240446042, "MATH205", 1007));
        dropStack.push(new DropRecord(240446013, "SENG212", 1008));

        System.out.print("====== Before Popping ======");
        dropStack.printStack();

        // Print last record
        dropStack.peek();

        // Delete last 2 record
        dropStack.pop();
        dropStack.pop();

        System.out.print("\n====== After Popping ======");
        dropStack.printStack();

        // Print last record
        dropStack.peek();


        System.out.println("========= Task 4: Integrated University Registration System =========\n");

        UniversitySystem universitySystem = new UniversitySystem();

        // Add 10 student to the list
        universitySystem.addStudent(new Student(240446030, "Sıla Özdemir", "Software", 2.44, 60));
        universitySystem.addStudent(new Student(240446036, "Ceren Göktürk", "Software", 3.64, 62));
        universitySystem.addStudent(new Student(240446025, "Bora Demir", "Software", 1.55, 45));
        universitySystem.addStudent(new Student(240446042, "Umut Turhan", "Software", 2.32, 30));
        universitySystem.addStudent(new Student(240446013, "Yağmur Kaya", "Software", 2.86, 90));
        universitySystem.addStudent(new Student(240446048, "Emre Yıldız", "Computer", 3.18, 75));
        universitySystem.addStudent(new Student(240446051, "Zeynep Aydın", "Software", 2.95, 54));
        universitySystem.addStudent(new Student(240446019, "Kaan Çelik", "Computer", 1.88, 36));
        universitySystem.addStudent(new Student(240446064, "Elif Arslan", "Software", 3.82, 96));
        universitySystem.addStudent(new Student(240446007, "Mert Şahin", "Computer", 2.10, 48));

        // Add 5 request to the queue
        universitySystem.addRegistrationRequest(new RegistrationRequest(240446030, "PHYS102", 1004));
        universitySystem.addRegistrationRequest(new RegistrationRequest(240446036, "SENG203", 1005));
        universitySystem.addRegistrationRequest(new RegistrationRequest(240446042, "MATH205", 1007));
        universitySystem.addRegistrationRequest(new RegistrationRequest(240446048, "CENG210", 1009));
        universitySystem.addRegistrationRequest(new RegistrationRequest(240446064, "SENG203", 1010));

        // Add 2 record to the stack
        universitySystem.addDropRecord(new DropRecord(240446025, "CENG210", 2001));
        universitySystem.addDropRecord(new DropRecord(240446019, "MATH205", 2002));

        // Delete requests
        universitySystem.processRegistrationRequest();
        universitySystem.processRegistrationRequest();
        universitySystem.processRegistrationRequest();
        universitySystem.processRegistrationRequest();

        // Print all things
        universitySystem.printSystem();

        // Sort students by their GPA and print all their data
        System.out.println("========== Students Sorted by GPA ==========\n");
        universitySystem.studentList.sortByGpa();
        universitySystem.studentList.printList();
    }
}
