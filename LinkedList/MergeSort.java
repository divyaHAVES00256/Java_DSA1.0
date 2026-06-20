public class MergeSort {    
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
    //make the ll
    public void addl(int data) {
        Node newnode = new Node(data);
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
    //1) mid 
    private Node findMid(Node head){
        if (head == null || head.next == null) return head;

        Node slow = head;
        Node fast = head.next;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; //reutn mid
    }
    
    //2)return head node of the sorted ll
    public Node mergesort(Node head){
        //base(empty or single node)
        if(head==null || head.next==null){
            return head;
        }
        //1 mid
        Node mid  = findMid(head);

        //2 Find mid and split the list
        Node rightHead = mid.next;
        mid.next = null; // split ll

        //recursion sorting
        Node left = mergesort(head); //left head
        Node right  = mergesort(rightHead);//right head

        //3 merge
        return merge(left, right);
    }

    //3) merge left n right
    private Node merge(Node leftHead, Node rightHead){
        Node mergeLL = new Node(-1);  //dummy node (start with -1)to merge the ll
        Node temp = mergeLL;//temp node(will keep track ofdummy ll)
        
        //insert in dummy ll
        while(leftHead!=null && rightHead!=null){
            if(leftHead.data<rightHead.data){
                temp.next = leftHead;
                leftHead = leftHead.next;
            } else {
                temp.next = rightHead;
                rightHead = rightHead.next;
            }
            temp = temp.next;
        }
        //left leftover
        while(leftHead!=null){
            temp.next = leftHead;
            leftHead=leftHead.next;
            temp = temp.next;
        }
        //right leftover
        while(rightHead!=null){
            temp.next = rightHead;
            rightHead = rightHead.next;
            temp = temp.next;
        }

        //return head of the merge ll;
        return mergeLL.next;
    }
    public static void main(String[] args) {
        MergeSort ll = new MergeSort();
        // 0 4 1 5 3 8 3 2 1 
        ;ll.addl(0);
        ll.addl(4);
        ll.addl(1);
        ll.addl(5);
        ll.addl(3);
        ll.addl(8);
        ll.addl(3);
        ll.addl(2);
        ll.addl(1);
        
        // System.out.println("head " + head.data + " tail " + tail.data);
        ll.print();
        head = ll.mergesort(head);
        ll.print();
        // System.out.println("head " + head.data + " tail " + tail.data);
    }
}
