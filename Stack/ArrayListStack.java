import java.util.ArrayList;

public class ArrayListStack {
    //implement stack using arraylist
    public static class Stack {
        static ArrayList<Integer> list = new ArrayList<>();
        //1) isEmpty
        public boolean isEmpty(){
            return list.size()==0; //if empty return true
        }

        //2) push(at the top)
        public void push(int data){
            list.add(data);
        }
        // push2(at the bottom)(O n)
        public void push2(int data){
            list.add(0, data);
        }

        //3)pop
        public int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        //4 peek
        public int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.get(list.size()-1);
        }
    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        // s.push2(0);
        // s.push2(10);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
        

    }
}