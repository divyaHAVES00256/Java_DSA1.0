public class Length {
    public static class Node {
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;

        }
    }

    public static Node head;
    public static Node tail;
    public static int length; //o(1)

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
    }

    public void addl(int data) {
        Node newnode = new Node(data);
        length++;
        if(head == null) {
            head = tail = newnode;
            return;
        }
        tail.next = newnode;
        tail = newnode;
    }
    public void addf(int data) {
        Node newnode = new Node(data);
        length++;
        if(head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }

    //length o(n)
    public int size(){
        Node temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    //optimize MiddleAdd a little bit(but using it and adding at head will give wrong length output)
    // public void addAtIndex(int index, int val) {
    //     //add first
    //     if(index==0){
    //         addf(val);
    //         length++;
    //         return;
    //     }
    //     Node newNode = new Node(val);
    //     length++;
    //     int i = 0;
    //     Node temp = head;
    //     if(index>=length){
    //         return;
    //     }
    //     while(i<index-1){
    //         temp = temp.next;
    //         i++;
    //     }
        
    //     newNode.next = temp.next;
    //     temp.next = newNode;
    // }

    
    
    public static void main(String [] args){
        Length ll = new Length();
        ll.addl(0);
        ll.addl(1);
        ll.addl(2);
        ll.addl(3);
        ll.addl(4);
        
        
        // ll.addAtIndex(8, 10);
        ll.print();

        System.out.println();
        // System.out.println(ll.size());


    }
       
}
