public class MiddleAdd {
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

    public void add(int data) {
        Node newnode = new Node(data);
        if(head == null) {
            head = tail = newnode;
            return;
        }
        tail.next = newnode;
        tail = newnode;
    }
    public void addf(int data) {
        Node newnode = new Node(data);
        if(head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }


    //print
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    //add data at given index(maam)
    public void addMiddle(int idx, int data) {
        //add at 0th
        if(idx==0){
            addf(data);
            return;
        }
        //other idx
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;
        while(i<idx-1){
            
            temp = temp.next;
            i++;
            // System.out.println(temp.data + " " + i);
        }

        //if idx is beyond tail 
        System.out.println(temp.data + " nn " + i);
        if(temp.next == null){
            System.out.println("Index out of bounds");
            return;
        }
        //when i = idx-1, insert data
        newNode.next = temp.next;
        temp.next = newNode;
    }
    
    
    public static void main(String [] args){
        MiddleAdd ll = new MiddleAdd();
        ll.add(0);
        ll.add(1);
        ll.add(2);
        ll.add(3);
        ll.add(4);
        ll.print();

        ll.addMiddle(5, 10);
        ll.print();
    }
}
