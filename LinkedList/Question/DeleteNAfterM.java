public class DeleteNAfterM {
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
    //delete n nodes after m nodes
    public static void delete(int n, int m){
        if(head==null){
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node temp = head;
        for(int i = 1; i<m; i++){
            temp = temp.next;
        }
        //temp is at mth node
        for(int i = 1; i<=n; i++){ //if n = 2 , loops runs 2 times
            temp.next = temp.next.next;
        }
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
    
        print();
        delete(1,1);
        print();
    }

}
