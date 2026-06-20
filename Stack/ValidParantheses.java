import java.util.*;
public class ValidParantheses {
    //1 froward analyze
    public static boolean validPar2(String str){
        Stack <Character> st = new Stack<>();
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if (ch == '{' || ch == '[' || ch == '(') {
                // opening
                st.push(ch);
            } else {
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
        if(st.isEmpty()){
            return true;
        } else {
            return false;
        }
    } 
    //2
    public static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '[' && close == ']') ||
               (open == '{' && close == '}');
    }
    public static void validPar(String str){
        Stack <Character> st = new Stack<>();
        int n = str.length();
        for(int i = n-1; i>=0; i--){
            //curr character
            char ch = str.charAt(i);
            //1 push closing char
            if(ch == '}' || ch == ']' || ch == ')'){
                // System.out.println(" push " + str.charAt(i));
                st.push(ch);
            } else {
                //2 if any opening comes
                //check if peek is same closing to it or not

                //3 if it is, and stack is not epmpty, pop closing 
                if(!st.isEmpty() && matches(ch, st.peek())){
                    // System.out.println(" pop " + str.charAt(i));
                    st.pop();
                } else {
                    //if opening comes and stack is empty or not eqaul to curr, stop function executiion
                    System.out.println("false");
                    return;
                }
            }
        }
        //no element left in string to analyze and stacak is emepty too, true
        if(st.isEmpty()){
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
    public static void main(String args[]){
        // String str = "({[()]}";
        // validPar(str);
        // System.out.println(validPar2(str));
        

        // str = "{[(])}";
        // validPar(str);
        // System.out.println(validPar2(str));


        // str = "()[{}]";
        // validPar(str);
        // System.out.println(validPar2(str));

        String str = "[)]";
        validPar(str);
        System.out.println(validPar2(str));
    }
}
