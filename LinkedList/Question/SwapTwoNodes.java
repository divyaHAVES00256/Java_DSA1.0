public class SwapTwoNodes {
    public class Node {
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public void swap(Node a, Node b){
        if(head==null||head.next==null||a==b){
            return;
        }

        Node prev = null;
        Node curra = head;
        Node currb ;
        //a detecion
        while(curra!=a){
            if(curra==null){
                break;
            }
            prev = curra;
            curra=curra.next;
        }
        //b detection
        currb = curra;
        while(currb!=b){
            if(currb==null){
                break;
            }
            currb = currb.next;
        }
        //after both loops stop running curra = a and currb = b;

        //break links
        curra.next = currb;
        currb.next = curra;

        
        
    }
}
