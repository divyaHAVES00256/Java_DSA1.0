import java.util.Stack;

public class Queue_Stack_Pop {
    public static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();//works as secondary storage

        //is empty
        public boolean isEmpty(){
            return s1.isEmpty();
        }

        //add O(1)
        // we are doing bottom add op
        public void add(int data) {
            s1.push(data);
        }

        //tpo of the stack O(n)
        public int remove(){
            if(isEmpty()){
                System.out.println("underflow");
                return -1;
            }
            
            //1 pop from s1 and push in s2
            while(!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            //2 pop the ele in s2
            int data = s2.pop();

            //3 pop from s2 and push in s1
            while(!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return data;
        }

        //peek O(n)
        public int peek(){
            if(s1.isEmpty()){
                System.out.println("underflow");
                return -1;
            }
            
            
            //1 pop from s1 and push in s2
            while(!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            //2 peek the ele in s2
            int data = s2.peek();

            //3 pop from s2 and push in s1
            while(!s2.isEmpty()) {
                s1.push(s2.pop());
            }
            return data;
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(3);
        q.add(5);
        q.add(7);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }

}
