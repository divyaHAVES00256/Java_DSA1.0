public class ZigZag {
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
    public static int len;
    //make the ll
    public void addl(int data) {
        Node newnode = new Node(data);
        len++;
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

    //form reverse then zig zag(using merge sort + palindrom concept)
    private Node findMid(){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow =slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    //rearrage into zigzag
    public void reorder(Node left, Node right){ 
        Node leftNext, rightNext;
        while(left!=null && right!=null){
            //track next nodes
            leftNext = left.next;
            rightNext = right.next;

            //insert
            left.next = right;
            right.next = leftNext;

            //change pointer
            left = leftNext;
            right = rightNext;
        }
        

        ////Used this concept in mergesort
        // Node dumm = new Node(-1);
        // Node temp = dumm;
        // while(left!=null && right!=null){
        //     //add left
        //     System.out.println("left "+left.data );
        //     temp.next = left;
        //     left = left.next;
        //     temp = temp.next;//move temp
        //     //add right
        //     System.out.println("right "+right.data);
        //     temp.next = right;
        //     right = right.next;
        //     temp = temp.next; //move temp
        // }
        // //leftover left(in odd)
        // while(left!=null){
        //     temp.next = left;
        //     left = left.next;
        //     temp = temp.next;//move temp
        // }
        // //leftover right
        // while(left!=null){
        //     temp.next = right;
        //     right = right.next;
        //     temp = temp.next;//move temp
        // }
        // head = dumm.next;
    }
    public void zigzag(){
        if(head==null || head.next==null || head.next.next==null){
            return;
        }
        
        //1 mid
        Node mid = findMid();
        Node right = mid.next;
        mid.next = null; 

        //2 reverse 2nd half(palindrom concept)
        Node prev = null;
        Node curr = right;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;

            prev = curr;
            curr = next;
        }
        right = prev; //right head 
        Node left = head; //left head

        //3 zig zag merge 2 halves
        reorder(left, right);
    }

    


    public static void main(String[] args){
        ZigZag ll = new ZigZag();
        ll.addl(1);
        ll.addl(2);
        ll.addl(3);
        ll.addl(4);
        ll.addl(5);
        ll.addl(6);
        // ll.addl(7);

        ll.print();
        ll.zigzag();
        ll.print();
    }
}
