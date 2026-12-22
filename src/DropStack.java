public class DropStack {

    // Node Class
    public class Node{
        DropRecord data;
        Node next;

        public Node(DropRecord data){
            this.data = data;
            this.next = null;
        }
    }

    Node top;

    public DropStack(){
        this.top = null;
    }

    // Add a record top of the stack
    public void push(DropRecord record){
        Node temp = new Node(record);

        // Stack is full
        if (temp == null){
            System.out.println("Stack overflow.");
            return;
        }

        temp.next = top;
        top = temp;
    }

    // Delete a record from the stack
    public DropRecord pop(){

        // Stack is empty
        if (top == null){
            System.out.println("\nStack underflow.");
            return null;
        }

        DropRecord removed = top.data;

        top = top.next;
        System.out.println("Removed ->"
                + " Student ID: " + removed.getStudentId()
                + " || Course Code: " + removed.getCourseCode()
                + " || Drop Time: " + removed.getDropTime()
        );


        return removed;
    }

    // Return last record
    public DropRecord peek(){

        // Stack is empty
        if (top == null){
            System.out.println("Stack is empty.");
            return null;
        }

        System.out.println("Peek ->"
                + " Student ID: " + top.data.getStudentId()
                + " || Course Code: " + top.data.getCourseCode()
                + " || Drop Time: " + top.data.getDropTime()
                + "\n"
        );

        return top.data;
    }

    // Print all drop record
    public void printStack(){

        // Stack is empty
        if (top == null){
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println();
        Node temp = top;
        while (temp != null){
            System.out.println("Student ID: " + temp.data.getStudentId()
                    + " || Course Code: " + temp.data.getCourseCode()
                    + " || Drop Time: " + temp.data.getDropTime());
            temp = temp.next;
        }
        System.out.println();
    }





}
