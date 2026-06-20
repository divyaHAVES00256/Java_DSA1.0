public class Reverse {
    public class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + "=>");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public void addLast(int data){
        //create new node
        Node newNode = new Node(data);
        size++;

        if(head==null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void reverse(){
        Node prevs = head.prev;
        Node curr = tail = head;
        Node next;

        while(curr!=null){
            //set next
            next = curr.next;
            //change links
            curr.next = prevs;
            curr.prev = next;
            // update ptr
            prevs = curr;
            curr = next;
        }
        head=prevs;
    }

    public static void main(String[] args) {
        Reverse dll = new Reverse();

        dll.addLast(1);
        dll.addLast(12);
        dll.addLast(13);
        dll.addLast(14);
        dll.addLast(15);
        System.out.println(size);
        dll.print();
        System.out.println(head.data+" "+tail.data);

        dll.reverse();
        dll.print();   
        System.out.println(head.data+" "+tail.data);
    }
}
