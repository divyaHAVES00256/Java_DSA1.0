import java.util.*;
public class SecGreatest {
    public static void secGreEle(int[] arr){
        for(int i = 0; i<arr.length; i++){
            boolean found = false;
            for(int j = i+1; j<arr.length; j++){
                if(arr[i]<arr[j]){
                    System.out.println(arr[j]);
                    found = true;
                    break;
                }
            }
            if(!found){
                System.out.println(-1);
            }
        }
    }
    public static void secGreEle2(int[] arr, int[] nextGre){
        Stack <Integer> st = new Stack<>();
        int n=arr.length;

        //start backwards
        for(int i = n-1; i>=0; i--){
            //1 pop until greater ele is not found in stack
            while(!st.isEmpty() && arr[i]>=arr[st.peek()]){
                st.pop();
            }
            //2 f stack is empty
            if(st.isEmpty()){
                nextGre[i]=-1;
            } else {
                //if not empty
                nextGre[i]=arr[st.peek()];
            }
            //3 keep pushing all the ele
            st.push(i);
        }
    }
    public static void main(String[] args) {
        int []arr = {6,8,0,1,1};
        secGreEle(arr);

        int []nextGre = new int[arr.length];
        secGreEle2(arr, nextGre);
        for(int ele : nextGre){
            System.out.print(" "+ele);
        }
    }
}
