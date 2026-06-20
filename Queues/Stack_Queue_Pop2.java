import java.util.*;

public class Stack_Queue_Pop2 {
    // here we are toggling between the usage of bothy the queues
    public static class Stack{
        static Queue<Integer> q1 = new LinkedList<>();
        static Queue<Integer> q2 = new LinkedList<>();


        //is empty
        public boolean isEmpty(){
            return q1.isEmpty() && q2.isEmpty();
        }

        //add
        public void push(int data){
            if(!q1.isEmpty()){
                q1.add(data);
            } else {
                q2.add(data);
            }
        }

        //remove
        public int pop() {
            if(isEmpty()){
                System.out.println("underflow");
                return -1;
            }

            int top = -1; // popped ele (rear of queue OR top of stack)

            //case 1 : q1 has elements and q2 is empty, then use q
            if(!q1.isEmpty()){
                
                while(!q1.isEmpty()) {
                    top = q1.remove();
                    if(q1.isEmpty()){
                        break;
                    }
                    q2.add(top);
                }
            } else {
                //case2 : use q2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    if(q2.isEmpty()){
                        break;
                    }
                    q1.add(top);
                }
            }

            return top;
        }

        //peek (rear OR top of the stack)
        public int peek() {
            if(isEmpty()){
                System.out.println("underflow");
                return -1;
            }

            int top = -1; // popped ele (rear of queue OR top of stack)

            //case 1 : q1 has elements and q2 is empty, then use q
            if(!q1.isEmpty()){
                while(!q1.isEmpty()) {
                    top = q1.remove();
                    q2.add(top);
                }
            } else {
                //case2 : use q2
                while(!q2.isEmpty()) {
                    top = q2.remove();
                    q1.add(top);
                }
            }

            return top;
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
