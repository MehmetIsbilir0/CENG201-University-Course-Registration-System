public class RegistrationQueue {

    // Node Class
    public class Node{
        RegistrationRequest data;
        Node next;

        public Node(RegistrationRequest data){
            this.data = data;
            this.next = null;
        }
    }

    Node front;
    Node rear;
    int size;

    public RegistrationQueue(){
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // Adding a request to the queue
    public void enqueue(RegistrationRequest request){
        Node new_node = new Node(request);

        // If queue is empty, the new node is both front and rear
        if (rear == null){
            front = rear = new_node;
            size++;
            return;
        }

        ++size;
        rear.next = new_node;
        rear = new_node;
    }

    // Deleting a request to the queue
    public RegistrationRequest dequeue(){

        // Queue is empty
        if (rear == null){
            System.out.println("Registration Queue is empty.");
            return null;
        }

        RegistrationRequest removedStudent = front.data;
        front = front.next;

        // If front is null, then rear is also null
        if (front == null){
            rear = null;
        }

        size--;
        return removedStudent;
    }

    // Size of the queue
    public int size(){
        return size;
    }

    // Print all requests
    public void printQueue(){

        // Queue is empty
        if (front == null){
            System.out.println("Queue is empty.\n");
            return;
        }

        Node temp = front;

        System.out.println();
        while (temp != null){
            System.out.println("Student ID: " + temp.data.getStudentId()
                    + " || Course Code: " + temp.data.getCourseCode()
                    + " || Request Time: " + temp.data.getRequestTime()
            );
            temp = temp.next;
        }
        System.out.println();
    }

}
