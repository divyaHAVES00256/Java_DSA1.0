import java.util.Stack;
public class Duplicate_Parentheses {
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
    

    public static boolean  hasDuplicateParentheses(String str) {
        Stack <Character> st = new Stack<>();

         //valid expression
        if(validPar2(str)) {
            for(int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);

                //if close came
                if(ch == '}' || ch == ']' || ch == ')') {
                    //if peek and curr_close equals peek = duplicate occur
                    if (st.peek() == '(' && ch == ')' ||
                    st.peek() == '{' && ch == '}' ||
                    st.peek() == '[' && ch == ']'
                    ){
                        return true;
                    } else {
                        //else pop element till first open parantheses, 
                        //pop operator and operand
                        if(!st.isEmpty()){
                            while (st.peek() != '(' && st.peek()!= '{' && st.peek()!= '[') {
                                st.pop();
                            }
                            // Pop the corresponding opening bracket
                            st.pop();
                        }
                    }
                } else {
                    //else anything came except close, push it
                    st.push(ch);
                }
            }
        } 
        //not a valid expresiion
        return false;
    }

    public static void main(String[] args) {
        // Test cases
        // System.out.println(hasDuplicateParentheses("((a+b))")); // true
        // System.out.println(hasDuplicateParentheses("{a+(b*c)}")); // false
        // System.out.println(hasDuplicateParentheses("[a]")); // false
        // System.out.println(hasDuplicateParentheses("(((x)))")); // true
        // System.out.println(hasDuplicateParentheses("{(a+b)}")); // true
        // System.out.println(hasDuplicateParentheses("{((a+b))}")); // true
        System.out.println(hasDuplicateParentheses("()")); // true

    }
}
