public class Reverse {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;

    public void addl(int data){
        Node newn = new Node(data);
        if(head==null){
            head=tail=newn;
            return;
        }
        tail.next=newn;
        tail=newn;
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
    
    //reverse O(n)
    public void reverse(){
        Node prev = null;
        Node curr = tail = head;// head and tail same = 0th ele
        //   System.out.println("        "  + curr.data + head.data + tail.data);
        Node next;
        while(curr!=null){
        //   System.out.println("        "  + curr.data + head.data + tail.data);

            next = curr.next;
            curr.next = prev;
            
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    public static void main(String[] args) {
        Reverse ll = new Reverse();
        ll.addl(1);
        ll.addl(2);
        ll.addl(3);
        ll.addl(4);
        ll.addl(-5);
        ll.addl(-8);
        ll.print();
        System.out.println(head.data+ " " +tail.data);

        ll.reverse();
        ll.print();
        System.out.println(head.data+ " " +tail.data);
        
    }
}
