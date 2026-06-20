import java.util.*;
public class reverse_queue {
                                                                                                                                                       
    public static Queue<Integer> reverseQueue(Queue<Integer> q) {
        Stack<Integer> s = new Stack<>();
        Queue<Integer> q2 = new LinkedList<>();

        while(!q.isEmpty()){
            s.push(q.remove());
        }

        while(!s.isEmpty()){
            q2.add(s.pop());
        }

        return q2;
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println("Original Queue: " + q);
        Queue<Integer> reversedQueue = reverseQueue(q);
        System.out.println("Reversed Queue: " + reversedQueue);
    }
}
