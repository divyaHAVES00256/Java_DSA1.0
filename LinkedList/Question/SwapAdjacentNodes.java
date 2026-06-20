
public class SwapAdjacentNodes {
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

    //swap adajacantkey 1 and key2
    public void swap(Node key1, Node key2){
        //empty or 1 node
        if(head==null || head.next==null || key1==key2){
            return;
        }

        //using reverse concept(find if key 1 and 2 are adjacant or not)
        Node prev = null;
        Node curr = head;
        while(curr!=null){
            if(curr==key1 && curr.next==key2){
                break;
            }
            prev = curr;
            curr = curr.next;
        }
        if (curr == null) return; // Not found or not adjacent

        //curr is key1 and curr.next is key2 and prev is left to curr
        Node y = curr.next;
        curr.next = y.next;
        y.next = curr;

        //if curr is head or prev is null(as we couldnt updated it)
        if(prev==null){
            head=y;
        }
        //if not head
        else {
            prev.next=y;
        }

    }

    public static void main(String[] args) {
        SwapAdjacentNodes list = new SwapAdjacentNodes();
        head = list.new Node(1);
        head.next = list.new Node(2);
        head.next.next = list.new Node(3);
        head.next.next.next = list.new Node(4);
        head.next.next.next.next = list.new Node(5);

        System.out.println("Before swapping : " );
        list.printList();

        list.swap(head, head.next.next); // Swaps nodes 2 and 3

        System.out.println("After swapping : ");
        list.printList();
    }
}
