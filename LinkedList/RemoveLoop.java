public class RemoveLoop {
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
    //print
    public static void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    
    //remove loop(assuming loop node is not head)
    public static void removeCycle(){
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        //1 detect loop
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            //loop detected
            if(slow==fast){
                cycle = true;
                break;
            }
        }
        //no loop
        if(cycle==false){
            return;
        }
        //2 loop node find (prev is a node before loop node)(slow and fast are at meet pnt)
        //loop present
        slow = head;
        Node prev = null;
        while(slow!=fast){
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        //3 remove loop(fast and slow are at loop node and prev at a node befoe loop)
        prev.next = null;
    }

    public static void main(String[] args){
        //1 2 3  4 5 6 7 2
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);
        head.next.next.next.next.next.next.next = head.next;
        

        removeCycle();
        print();
    }

}
