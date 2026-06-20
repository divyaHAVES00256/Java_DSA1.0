// queue using two statcks
import java.util.Stack;

public class Queue_Stack_Push {
    public static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();//works as secondary storage

        //is empty
        public boolean isEmpty(){
            return s1.isEmpty();
        }

        //add O(n)
        // we are doing bottom add op
        public void add(int data) {
            //1 pop from s1 and push in s2
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }

            //2 push the ele in s1
            s1.push(data);

            //3 pop from s2 and push in s1
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }

        // public void add(int data) {
        //     while(s1.isEmpty()){
        //         s1.push(data);
        //         return;
        //     }
        //     int top = s1.pop();
        //     add(data);
        //     s1.push(top);
        // }

        //remove O(1)
        //tpo of the stack
        public int remove(){
            if(isEmpty()){
                System.out.println("underflow");
                return -1;
            }
            return s1.pop();
        }

        //peek O(1)
        public int peek(){
            if(s1.isEmpty()){
                System.out.println("underflow");
                return -1;
            }
            
            return s1.peek();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(3);
        q.add(5);
        q.add(7);
        //1 3 5 7
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
}