



public class Remove {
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

    public void removeFirst(){
        if(head==null){
            return;
        }
        if(head.next==null){
            head=tail=null;
            size--;
            return;
        }  
        head = head.next;
        head.prev = null;
        size--;
    }
    public void removeLast(){
        if(head==null){
            return;
        }
        if(head.next==null){
            head=tail=null;
            size--;
            return;
        }  
        tail = tail.prev;
        tail.next = null;
        size--;
    }


    public static void main(String[] args) {
        Remove dll = new Remove();

        dll.addLast(1);
        dll.addLast(12);
        dll.addLast(13);
        dll.addLast(14);
        dll.addLast(15);
        System.out.println(size);
        dll.print();

        dll.removeFirst();
        System.out.println(size);
        dll.print();

        dll.removeLast();
        System.out.println(size);
        dll.print();

        dll.removeLast();
        System.out.println(size);
        dll.print();
    }
}
