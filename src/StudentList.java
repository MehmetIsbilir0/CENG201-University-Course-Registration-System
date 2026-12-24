public class StudentList {

    // Node Class
    public class Node{
        Student data;
        Node next;

        Node (Student data){
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    public StudentList(){
        this.head = null;
    }

    // Add a new student end of the list
    public void addStudent(Student s){
        Node new_node = new Node(s);

        // List is empty
        if (head == null){
            head = new_node;
            return;
        }

        Node temp = head;

        // Finds the last node
        while (temp.next != null){
            temp = temp.next;
        }

        temp.next = new_node;

    }

    // Deletes a student from the list by ID
    public void removeStudent(int id){
        Node currNode = head;
        Node prev = null;

        // The head node to be deleted
        if (currNode != null && currNode.data.getStudentId() == id){
            head = currNode.next;
            System.out.println("Found and deleted ->" +
                    " ID: " + currNode.data.getStudentId() +
                    " || Name: " + currNode.data.getName() +
                    " || Department: " + currNode.data.getDepartment() +
                    " || GPA: " + currNode.data.getGpa() +
                    " || Completed Credits: " + currNode.data.getCompletedCredits()
            );
            System.out.println();
            return;
        }

        // Search for the student if it is not the head
        while (currNode != null && currNode.data.getStudentId() != id){
            prev = currNode;
            currNode = currNode.next;
        }

        // If the id was present
        if (currNode != null){
            prev.next = currNode.next;
            System.out.println("Found and deleted ->" +
                    " ID: " + currNode.data.getStudentId() +
                    " || Name: " + currNode.data.getName() +
                    " || Department: " + currNode.data.getDepartment() +
                    " || GPA: " + currNode.data.getGpa() +
                    " || Completed Credits: " + currNode.data.getCompletedCredits()
            );
            System.out.println();
        }

        // If the id was not present
        if (currNode == null){
            System.out.println(id + " not found.\n");
        }

    }

    // Find a student in the list
    public String findStudent(int id){
        Node current = head;

        while (current != null){
            if (current.data.getStudentId() == id){
                return ("Found Student -> " +
                        " ID: " + current.data.getStudentId() +
                        " || Name: " + current.data.getName() +
                        " || Department: " + current.data.getDepartment() +
                        " || GPA: " + current.data.getGpa() +
                        " || Completed Credits: " + current.data.getCompletedCredits() +
                        "\n ");
            }
            current = current.next;
        }
        // Student not found
        return ("Student not found.\n");
    }

    // Print all students
    public void printList(){
        Node currNode = head;

        if (currNode == null){
            System.out.println("Student list is empty.\n");
        }else {
            while (currNode != null){
                System.out.println("ID: " + currNode.data.getStudentId() +
                        " || Name: " + currNode.data.getName() +
                        " || Department: " + currNode.data.getDepartment() +
                        " || GPA: " + currNode.data.getGpa() +
                        " || Completed Credits: " + currNode.data.getCompletedCredits()
                );
                currNode = currNode.next;
            }
            System.out.println();
        }
    }

    // Sort students by their GPA
    public void sortByGpa(){
        if (head == null || head.next == null){
            System.out.println("List is empty OR already sorted.");
            return; // List is empty or has only 1 student
        }

        boolean swapped = true;

        while (swapped){
            swapped = false;
            Node current = head;

            while (current.next != null){
                // Swap student data if out of order
                if (current.data.getGpa() > current.next.data.getGpa()){
                    Student temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        }
    }
}
