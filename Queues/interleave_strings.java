//interleave two haves
import java.util.*;
public class interleave_strings{
    public static void interleave(String s1, String s2){
        // int n = s1.length();
        // int m = s2.length();
        // StringBuilder sb = new StringBuilder();
        
        // for (int i = 0; i < Math.max(n, m); i++) {
        //     if (i < n) {
        //         sb.append(s1.charAt(i));
        //     }
        //     if (i < m) {
        //         sb.append(s2.charAt(i));
        //     }
        // }
        
        // System.out.println(sb.toString());

    }
    public static void interleave2(String s1){
        //using queue
        Queue<Character> q1 = new LinkedList<>();
        Queue<Character> q2 = new LinkedList<>();
        
        //fill first half
        for(int i = 0; i<s1.length()/2; i++){
            q1.add(s1.charAt(i));
        }

        for(int i = s1.length()/2; i<s1.length(); i++){
            q2.add(s1.charAt(i));
        }

        StringBuilder sb = new StringBuilder();
        while(!q1.isEmpty()|| !q2.isEmpty()){
            if(!q1.isEmpty()){
                sb.append(q1.remove());
            }        
            if(!q2.isEmpty()){
                sb.append(q2.remove());
            }    
        }

        System.out.println(sb.toString());
    }
    public static void main(String[] args) {
       String s= "strigs";

        interleave2(s);
    }
}