import java.util.*;
public class ReverseString {
    //m1 O (n)
    public static String reverse(String str){
        String revStr = "";
        for(int i = str.length()-1; i>=0; i--){
            revStr += str.charAt(i);
        }

        return revStr;
    }

    //m2 two pointer approach
    public static String reverse2(String str){
        StringBuilder st = new StringBuilder(str);
        int f = 0, l = st.length()-1;
        while(f<l){ // Use f < l instead of f != l to ensure all characters are swapped
            char temp = st.charAt(f);
            st.setCharAt(f, st.charAt(l)); // Use setCharAt to modify characters
            st.setCharAt(l, temp);
            f++;
            l--; 
        }
        return st.toString();//the modified string
    }

    //m3 using stack
    public static String reverse3(String str){
        str = str.trim();
        StringBuilder st = new StringBuilder();

        Stack<Character> s = new Stack<>();
        for(int i=0; i<str.length(); i++){
            s.push(str.charAt(i));//insert char in stack
        }
        while(!s.isEmpty()){
            st.append(s.pop());//pop stack and append in st
        }
        return st.toString();
    }

    public static void main(String[] args) {
        String str = " Hello therefolks! I'm Divya ";
        System.out.println(reverse(str));
        System.out.println(reverse2(str));
        System.out.println(reverse3(str));

    }
}
