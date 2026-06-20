public class FindLoopNode {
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
    
    //which node forming loop?
    public static int findCycle(){
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null){
            //move slow and fast
            slow = slow.next;
            fast = fast.next.next;
            
            //loop detection
            if(slow==fast){
                //if slow fast equal(or loop is present) , make slow head 
                slow=head;
                //find the loop node
                while(slow!=fast){
                    //move slow and fast 1 step per time when they become equal
                    slow=slow.next;
                    fast=fast.next;
                } 
                //it is the node which is forming the loop(we can also return fast node)
                return slow.data;

            }
        }
        return -1; // no loop present
    }
     
    public static void main(String[] args){
        //1 2 3 3 4 5 6 7 1
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        head.next.next.next.next.next = new Node(6);
        head.next.next.next.next.next.next = new Node(7);
        head.next.next.next.next.next.next.next = head;
        System.out.println(findCycle());


    }
}
