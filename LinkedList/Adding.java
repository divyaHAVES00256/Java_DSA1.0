
public class Adding{
    //Create linked list blueprint
    public static class Node {
        int data; 
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    //1) Using add first methed to add nodes in a ll
    public void addFirst(int data) {
        //1) create a new node(new object of the Node class)
        Node newNode = new Node(data);

         //add a node in a ll, if ll is initially empty
        if(head == null) {
            head = tail = newNode; // pnt the address of newnode in h and t
            return; 
        } 

        //2) newNode's next = head
        newNode.next = head;

        //3) head(previos node head refrence) change to newNead
        head = newNode;
    }

    //2) Using last first methed to add nodes in a ll
    public void addLast(int data) {
        //1) create a new node(new object of the Node class)
        Node newNode = new Node(data);

         //add a node in a ll, if ll is initially empty
        if(head == null) {
            head = tail = newNode; // pnt the address of newnode in h and t
            return; 
        } 

        //2) tails adress is now point towards new node
        tail.next = newNode;

        //3) head(previos node head refrence) change to newNead
        tail = newNode;
    }


    //print the linked list
    public  void print() {
        if(head==null){
            System.out.print("Empty Linked List");
            return;
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    //get the element 
    public int get(int index) {
        Node temp = head;
        int i = 0;
        while(temp!=null){
            if(i==index){
                return temp.data;
            } else {
                temp = temp.next;
                i++;
            }
        }
        return -1;
    }
    
    
    public static void main(String[] args) {
        //create LinkedList object(ll) to create a linklist
        Adding ll = new Adding();

        //add first in ll [4, 3, 2]
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);

        //add lasst[0,1]
        ll.addLast(1);
        ll.addLast(0);

        //print the linked list[4,3,2,1,0]
        ll.print();

        //get the element from index
        System.out.println( ll.get(4));
    }
}
