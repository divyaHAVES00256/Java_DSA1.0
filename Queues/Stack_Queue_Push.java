import java.util.LinkedList;
import java.util.Queue;

public class Stack_Queue_Push{
    public static class Stack{
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();

        //is empty
        public boolean isEmpty() {
            return q1.isEmpty();
        }

        //push O(n)
        //we are adding in front , hence when we pop, last added will be removed first(lifo)
        public void push(int data) {
            //1 remove from q1 and add to q2
            while(!q1.isEmpty()) {
                q2.add(q1.remove());
            }

            //2 add the ele in q1
            q1.add(data);

            //3 remove from q2 and add to q1
            while(!q2.isEmpty()) {
                q1.add(q2.remove());
            }
        }

        //remove O(1)
        //in queue ele are added in rear but  
        //here we've added in front,hence while doing fifo, last added ele will be popped first
        public int pop(){
            if(q1.isEmpty()) {
                System.out.println("Underflow");
                return -1;
            }

            return q1.remove();
        }

        //peek O(1)
        //peek front (that is actually ctop of the statck)
        public int peek(){
            if(q1.isEmpty()) {
                System.out.println("Underflow");
                return -1;
            }

            return q1.peek();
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