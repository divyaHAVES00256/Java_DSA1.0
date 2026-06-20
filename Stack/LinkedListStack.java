public class LinkedListStack {
    static class Node{
        int data;
        Node next;
        Node(int datan){
            this.data = datan;
            this.next = null;
        }
    }
    static class Stack{
        static Node head = null;
        //size of ll
        int size(){
            Node temp = head;
            int size = 0;
            while(temp!=null){
                temp=temp.next;
                size++;
            }
            return size;
        }
        //1 isEmpty
        public boolean isEmpty(){
            return head == null; //if head is null return true
        }
        //2 push (addfirst / add at top)
        public void push(int data){
            Node newNode = new Node(data);
            if(isEmpty()){
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }
        //push2 (addLast / add at bottom)(O n)
        
        public void push2(int data){
            Node newNode = new Node(data);
            if(isEmpty()){
                head = newNode;
                return;
            }
            Node temp = head;
            Node prev = null;
            while(temp!=null){
                prev = temp;
                temp = temp.next;
            }
            prev.next = newNode;
        }

        //3 pop (removefirst)
        public int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        //4 peek
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push2(0);


        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}
