import java.util.*;

public class Stack_Queue_Pop{
    public static class Stack{
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>(); // its a secondary queue

        //is empty
        public boolean isEmpty() {
            return q1.isEmpty() && q2.isEmpty();
        }

        //push O(1)
        //normally add in rear
        public void push(int data) {
           q1.add(data);
        }

        //remove O(n)
        //since we are normally adding, our rear will be top of the stack
        public int pop(){
            if(q1.isEmpty()) {
                System.out.println("Underflow");
                return -1;
            }

            //1 Move all elements except the last one from q1 to q2
            while(q1.size()>1) {
                q2.add(q1.remove());
            }

            //2 pop last element left in the queue (top ofthe stack)
            int data = q1.remove();

            //3 pop from q2, push in q1
            while(!q2.isEmpty()){
                q1.add(q2.remove());
            }
            return data;
        }

        //peek O(n)
        //peek rear (top of the stack)
        public int peek(){
            if(q1.isEmpty()) {
                System.out.println("Underflow");
                return -1;
            }

            //1 Move all elements except the last one from q1 to q2
            while(q1.size()>1) {
                q2.add(q1.remove());
            }

            //2 peek last element left in the q1 and and add it in q2 at last
            int data = q1.peek();
            q2.add(q1.remove());

            //3 pop from q2, push in q1
            while(!q2.isEmpty()){
                q1.add(q2.remove());
            }

            return data;
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(3);
        s.push(5);
        s.push(7);

        //7 5 3 1
        while(!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }

    }

}
