public class Delete {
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
    public static int length;
    //make the ll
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
    //print
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    //delete method(delete from tail);
    public int deletelast(){
        if(size()==0){
            System.out.println("Empty Linked List");
            return -1;
        } else if(size()==1){
            int val = head.data;
            head=tail=null;
            length=0;
            return val;
        }

        //
        Node prev = head;
        for(int i = 0; i<size()-2; i++){
            prev = prev.next;
        }
        int val = prev.next.data;//tail data
        prev.next = null;
        tail = prev;
        return val;


        //or
        // for(int i = 0; i<size(); i++) {
        //     if(i==size()-2){
        //         Node val = prev.next;
        //         prev.next = null;
        //         tail = prev;
        //         return val.data;
                
        //     }
        //     prev = prev.next;
        // }
        // return -1;
    }
    public int size(){
        int count = 0;
        Node temp = head;
        while(temp!=null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    //delete method(delete from head);
    public int deletefirst(){
        //border case(empty or size 1)
        if(size()==0){
            System.out.println("Empty Linked List");
            return -1;
        } else if(size()==1){
            int val = head.data;
            head=tail=null;
            length=0;//decrease length to when node deleted
            return val;
        }

        int val = head.data;
        head = head.next;
        length--;
        return val;
        

        //or
        // Node temp = head;
        // head = temp.next;
        // return temp.data;
    }

    public static void main(String[] args) {
        Delete ll = new Delete();
        ll.addl(10);
        ll.addl(1);
        ll.addl(2);
        ll.addl(3);
        ll.addl(4);
        ll.addl(-5);
        ll.addl(-8);

        ll.print();
        System.out.println(ll.deletefirst());
        ll.print();
        System.out.println(length);

        System.out.println(ll.deletelast());
        ll.print();
        System.out.println(ll.size());

        
    }
}
