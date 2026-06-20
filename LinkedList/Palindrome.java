

public class Palindrome {
    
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

    //tc=O(n^2)
    public boolean isPalindrome(){
        Node f = head;
        for(int i = 0; i<length/2; i++){
            Node s = f;
            for(int j = i; j<length-i-1; j++){
                s = s.next;
            }
            if(s.data!=f.data){
                return false;
            }
            f = f.next;
        }
        return true;
    }
    ////array
    public static int[] arr = new int[10000];
    public boolean isPalindrome1(){
        if(head==null || head.next==null){
            return true;
        }
        Node temp = head;
        int i = 0;
        while(temp!=null){
            arr[i]=temp.data;
            i++;
            temp = temp.next;
        }
        int left = 0;
        int right = i-1;
        while(left<right){
            if(arr[left++]!=arr[right--]){
                return false;
            }
        }
        return true;
    }
    //////two pointer tc=O(n)
    public Node findMid2(){
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(slow.data);
        return slow;//mid when either fast(even) or fast.next(odd) is null
    }
    public boolean isPalindrome2(){
        //base case(empty or 1 node)
        if(head==null || head.next==null){
            return true;
        }
        //1. find mid
        Node mid  = findMid2();

        //2. reverse right hafl
        Node prev = null;
        Node curr = mid;
        Node nex;
        while(curr!=null){
            nex = curr.next;
            curr.next = prev;

            prev = curr;
            curr = nex;
        }
        Node right = prev; // prev has reached at end and is head of right
        Node left = head; // head of left

        //3. check left and right
        while(right!=null){
            if(left.data==right.data){
                return false;
            }
            right = right.next;
            left = left.next;
        }
        return false;

    }


    
    public static void main(String[] args) {
        Palindrome ll = new Palindrome();
        // ll.addl(0);
        // ll.addl(1);
        // ll.addl(2);
        // ll.addl(3);
        // ll.addl(4);
        // ll.addl(-5);
        // ll.addl(-8);
        // ll.addl(3);
        // ll.addl(1);
        // ll.addl(0);
        ll.print();

        System.out.println(ll.isPalindrome1());
        ll.print();
    }
}
