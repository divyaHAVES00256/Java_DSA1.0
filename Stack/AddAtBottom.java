import java.util.*;

public class AddAtBottom {
    public static void bottomPush(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);//3 when stack is epty = push data
            return;
        }
        int top = s.pop(); //1 pop all the elememts one by one
        System.out.println("top "+top);
        bottomPush(s, data); //2 call the fun everytime pop
        System.out.println(" push" + s.push(top));//4 push elements from explicit stack in original stack 
    }

    public static void addbtm(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        addbtm(s, data);
        s.push(top);
    }
    public static void main(String[] args){
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(6);

       
        bottomPush(s, 0);
        // addbtm(s, 0);
        while(!s.isEmpty()) {
            System.out.println(s.pop());
        }

    }
}
