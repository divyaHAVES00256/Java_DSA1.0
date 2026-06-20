import java.util.Deque;
import java.util.LinkedList;

public class Queue_Deque {
    static class Queue{
        Deque<Integer> deque = new LinkedList<>();


        //add
        void add(int data){
            deque.addLast(data);
        }

        //remove
        int remove(){
            if(deque.isEmpty()){
                return -1;
            }

            return deque.removeFirst();
        }

        //peek
        int peek(){
            if(deque.isEmpty()){
                return -1;
            }

            return deque.getFirst();
        }

        //isEmpty
        boolean isEmpty(){
            return deque.isEmpty();
        }
    }
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        //10 20 30 
        System.out.println("Front element: " + queue.peek()); // Should print 10
    }
}
