import java.util.*;
public class ReverseStack {
    static void print(Stack<Integer> s){
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }
    //1 space and time O n(using new stack )
    public static Stack<Integer> reverse(Stack<Integer> s){
        Stack<Integer> newS = new Stack<>();
        while(!s.isEmpty()){
            newS.push(s.pop());
        }
        return newS;
    }

    //2 space(1) and time(n) (using recursion)
    static void bottomPush(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);//3 when stack is empty = push data
            return;
        }
        int top = s.pop(); //1 pop all the elememts one by one
        bottomPush(s, data); //2 call the fun everytime pop
        s.push(top);//4 push elements from explicit stack in original stack 
    }
    public static void reverse2(Stack<Integer> s){
        while(s.isEmpty()){
            return;
        }
        int top = s.pop();
        reverse2(s);
        bottomPush(s,top);

    }

    public static void rev(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        rev(s, top);
        s.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        //6 4 3 2 1
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(6);
        print(s);
        
        // Stack<Integer> newS = reverse(s);
        // while(!newS.isEmpty()){
        //     System.out.println(newS.pop());
        // }
        
        //1 2 3 4 6
        // reverse2(s);
        // print(s);
    }
}
