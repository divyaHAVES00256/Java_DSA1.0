
public class LinkedList {
    //Create linked list blueprint
    public static class Node {
        int data; 
        Node next; //Node type cus we are pointing next nodes address in "next" 

        //constructor creation
        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    //head and tail of class( Node) type
    public static Node head;
    public static Node tail;
    

    public static void main(String[] args) {
        //create LinkedList object(ll) to create a linklist
        LinkedList ll = new LinkedList();

    }
    
}
