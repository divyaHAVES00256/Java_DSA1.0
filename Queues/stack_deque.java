import java.util.Deque;
import java.util.LinkedList;

public class stack_deque {
    static class Stack{
        Deque<Integer> deque = new LinkedList<>();

        //push
        void push(int data){
            deque.addLast(data);
        }

        //pop
        int pop(){
            //added ;last will be removed first
            if(deque.isEmpty()){
                System.out.println("underflow");
                return -1;
            }

            return deque.removeLast();
        }

        //peek
        int peek(){
            //added last will be ppeked
            if(deque.isEmpty()){
                System.out.println("underflow");
                return -1;
            }

            return deque.getLast();
        }

        //isEmpty
        boolean isEmpty(){
            return deque.isEmpty();
        }
    }
    public static void main(String[] args) {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        //10 20 30 
        System.out.println("Top element: " + stack.peek()); // Should print 30
       
        
    }


}
