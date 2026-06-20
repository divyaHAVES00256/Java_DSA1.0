public class Addition {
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
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void addFirst(int data){
        //create new node
        Node newNode = new Node(data);
        size++;

        if(head==null){
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head.prev = newNode;
        head = newNode;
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



    public static void main(String[] args) {
        Addition dll = new Addition();

        dll.addFirst(1);
        dll.addFirst(12);
        dll.addFirst(13);
        dll.addFirst(14);
        dll.addFirst(15);

        System.out.println(size);
        dll.print();

        dll.addLast(1);
        dll.addLast(12);
        dll.addLast(13);
        dll.addLast(14);
        dll.addLast(15);
        System.out.println(size);
        dll.print();
        


    }
}
