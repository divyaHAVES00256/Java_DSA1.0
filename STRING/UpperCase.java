
import java.util.*;


public class UpperCase {
    public static void main(String[] args) {

        // m1) using StringBuilder 
        String str = "hi, this is auhghgv jhvjj jhv bstring ";

        StringBuilder sb = new StringBuilder(str);

        for (int i = 0; i < str.length(); i++) {
            if(i == 0){
                sb.setCharAt(i, Character.toUpperCase(str.charAt(i)) );
            }
            else if(str.charAt(i) == ' '){
                    if (i+1 < str.length()){
                        sb.setCharAt(i+1, Character.toUpperCase(str.charAt(i + 1)) );
                    }
            }
        }
        System.out.println(sb.toString());
        
        // m2) usin new string
        String newStr = str;

        for (int i = 0; i < str.length(); i++) {
            if(i == 0){
                newStr = Character.toUpperCase(newStr.charAt(i)) + newStr.substring(i + 1);
            }
            else if(str.charAt(i) == ' '){
                    if (i+1 < str.length()){
                        newStr = newStr.substring(0, i + 1) + Character.toUpperCase(newStr.charAt(i + 1)) + newStr.substring(i + 2);
                    }
            }
        }
        System.out.println(newStr);

        // m3)
        StringBuilder sbtr = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0));
        sbtr.append(ch);

        for (int i = 1; i < str.length(); i++) {
            if(str.charAt(i) == ' ' && i< str.length()-1){
                sbtr.append(str.charAt(i));
                i++;
                sbtr.append(Character.toUpperCase(str.charAt(i)));
            }  
            else {
                sbtr.append(str.charAt(i));
            }
        }
        System.out.println(sbtr.toString());
        
    }
}