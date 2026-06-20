import java.util.*;
public class Stock_Span {
    //m1 brute force
    public static void span(int arr[]){
        int ct = 0;
        int maxSpan = 0;
        for(int i = 0; i<arr.length; i++){
            for(int j = i; j>=0; j--){
                if(arr[j]>arr[i]){
                    break;
                }
                ct =( i-j)+1;
                maxSpan = Math.max(maxSpan, ct);
            }
            System.out.print(" " + ct);
        }
        System.out.print("Max Span : " + maxSpan);
    }
    //m1 stack
    public static void span2(int arr[], int[] span){
        Stack <Integer> st= new Stack<>();
        span[0]=1;
        st.push(0);
        for(int i = 1; i<arr.length; i++){
            int currPrice = arr[i];
            while(!st.isEmpty() && currPrice>=arr[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()){
                span[i] = i+1;
                System.out.println(" a " + span[i] + " i " + i);
            } else {
                span[i] = i - st.peek();
                System.out.println("b  " + span[i] + " i " + i);
            }
            st.push(i);
        }
        
    }
    public static void main(String[] args) {
        int arr[] = {100, 80, 60, 70, 60, 85, 100};
        int span[] = new int[arr.length];
        // System.out.println("hello");
        // span(arr);

        span2(arr, span);
        for(int var : span) {
            System.out.print(" " + var);
        }
       
    }
}
