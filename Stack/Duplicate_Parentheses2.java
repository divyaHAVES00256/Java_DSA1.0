import java.util.*;
public class Duplicate_Parentheses2 {
    public static boolean validPar2(String str){
        Stack <Character> st = new Stack<>();

        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);

            // push opening
            if (ch == '{' || ch == '[' || ch == '(') {
                st.push(ch);
            } else if (ch == '}' || ch == ']' || ch == ')') {
                //closing
                if(st.isEmpty()){
                    //close came but stack is empty
                    return false;
                }
                //closing and opening matches, pop 
                if (st.peek() == '(' && ch == ')' ||
                    st.peek() == '{' && ch == '}' ||
                    st.peek() == '[' && ch == ']'
                ) {
                    st.pop();
                } else {
                    return false;
                }
            }
        }
        return st.isEmpty(); // Stack should be empty for a valid expression
    } 
    
    public static boolean hasDuplicateParentheses(String str) {
        if(!validPar2(str)){
            return false;
        }

        Stack<Character> s = new Stack<>();
        for(int i = 0; i<str.length(); i++) {
            char ch = str.charAt(i);
            //close 
            if(ch == ')') {
                //1count for oprand and oprater
                int count = 0;
                //2 pop till fisrt open comes
                while(!s.isEmpty() && s.pop()!='('){
                    count++;
                }
                //3 duplicate when no operand and oprator comes;
                if(count<1){
                    return true;
                }
            } else {
                //push open
                s.push(ch);
            }
        }
        return false; //no duplicate
    }
    public static void main(String[] args) {
        // Test cases
        System.out.println(hasDuplicateParentheses("((a+b))")); // true
        System.out.println(hasDuplicateParentheses("(a+(b*c))")); // false
        System.out.println(hasDuplicateParentheses("(a)")); // false
        System.out.println(hasDuplicateParentheses("(((x)))")); // true
        System.out.println(hasDuplicateParentheses("((a+b))")); // true
        System.out.println(hasDuplicateParentheses("((a+b)+(c+d))")); // false
        System.out.println(hasDuplicateParentheses("()")); // true
        System.out.println(hasDuplicateParentheses("((a+b))")); 
        System.out.println(hasDuplicateParentheses("(a+b)")); 

    }
}
