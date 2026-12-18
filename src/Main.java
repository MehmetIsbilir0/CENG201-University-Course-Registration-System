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

    }
}
