// import java.lang.classfile.components.ClassPrinter.ListNode;

public class RemoveNth {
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

    //size
    public int size(){
        int count = 0;
        Node temp = head;
        while(temp!=null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
///delete at index from first(0th indexing)
    public void deleteAtIndex(int index) {
        if(size()==0){ //empty ll
            System.out.println("Empty");
            return;
        } else if(index<0 || index>=size()){ //not in range index
            System.out.println("out of bound index");
            return;
        } 
        // for head deletion
        if(index==0){ 
            head=head.next;
            return;
        } else {
            Node temp = head;
            for(int i = 0;i < index-1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;//temp=idx-1
           
            if(temp.next==null){ //simply we are just setting tail ptr
                tail = temp;
            }
        }
    }

    ///delete at index from last(start from last=>1 idx)
    public void deleteNthIndex(int idx) {
        if(size()==0 || idx>size() || idx <= 0){ //empty ll
            System.out.println("Empty or invalid");
            return;
        }
        
        //head node delete
        if(idx==size()){
            head = head.next;
            return;
            
        } else {
            Node temp = head;
            int n = size()-idx;//element-1th no from start
            for(int i = 0; i<n-1; i++){
                temp = temp.next;
            }

            //now we are at i=n(nth ele no ie a ele before idx)
            temp.next = temp.next.next;
            
            if(temp.next==null){//set tail ptr for last ele deletion
                tail=temp;
            }
        }
    }
    //in contest cal size in fuction(maam)
    public void deleteNthFromEnd(int n){
        if(head==null){//empty list
            return;
        }
        int sz = 0;
        Node temp = head;
        while(temp!=null){
            sz++;
            temp = temp.next;
        }
        
        //invalid n
        if(n<=0 || n>sz){
            System.out.println("invalid");
            return;
        }

        //head
        if(n==sz){
            head = head.next; //remove first
            return;
        }
        //other
        int i = 1;
        int prevEle = sz-n; //ele prev to nth
        Node tempn = head;
        while(i<prevEle){ 
            tempn=tempn.next;
            i++;
        }
        tempn.next = tempn.next.next; //we are at temp = prevEle here
        if(temp.next==null){//set tail ptr for last ele deletion
            tail=temp;
        }
    }

    //leet
    public Node removeNthFromEnd(Node head, int n) {
        Node fast = head, slow = head;
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }
        if (fast == null) {
            return head.next;
        }
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    public static void main(String[] args) {
        RemoveNth ll = new RemoveNth();
        ll.addl(10);
        ll.addl(1);
        ll.addl(2);
        ll.addl(3);
        ll.addl(4);
        ll.addl(-5);
        ll.addl(-6);

        ll.print();
        System.out.println(head.data+" mmm "+ tail.data);
        
       
        // ll.deleteNthIndex(1);
        // ll.print();
        
        
        ll.deleteNthFromEnd(7);
        ll.print();
        System.out.println(head.data+" mmm "+ tail.data);
    }
}
