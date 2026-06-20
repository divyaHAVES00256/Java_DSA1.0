public class Queue_LL {
    static class Node{
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
     
    static class Queue{
        static Node head = null;
        static Node tail = null;

        //is empty O(1)
        public boolean isEmpty() {
            return head==null && tail==null;
        }

        //add (tail is rear) O(1)
        //add in from ll
        public void add(int data) {
            Node newNode = new Node(data);

            //add in empty queue(ll);
            if(head==null){
                head=tail=newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        //remove (head is front) O(1)
        //delete first from ll
        public int remove() {
            if(isEmpty()){
                System.out.println("Underflow");
                return -1;
            }
            int front = head.data;
            if(head==tail) {
                tail = head = null;
            } else {
                head = head.next;
            }
            return front;
        }

        //peek (head is front) O(1)
        public int peek(){
            if(isEmpty()){
                System.out.println("Underflow");
                return -1;
            }

            return head.data;
        }
    }

    public static void main(String [] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

        // 1 2 3 4
        while (!q.isEmpty()){
            System.out.println(q.remove());
        }
    }
}
