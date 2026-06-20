import java.util.*;

public class Max_Histogram {
    ///optimized O(n)
    public static void max_area2(int[] arr) {
        Stack <Integer> s = new Stack<>();

        //next small right
        int[] r = new int [arr.length];

        for(int i = arr.length-1; i>=0; i--) {
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }

            if(s.isEmpty()) {
                //if no rigth small, insert legth
                r[i] = arr.length;
            } else {
                //else insert, peek(next small)
                r[i] = s.peek();
            }

            s.push(i);
        }

        //next small left 
        while(!s.isEmpty()) {
            s.pop();
        }

        int[] l = new int[arr.length];

        for(int i = 0; i<arr.length; i++) {
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                System.out.println(s.isEmpty() + " bcbcv  " + arr[i]+" " + i + " " + arr[s.peek()]);
                s.pop();
            }
            
            if(s.isEmpty()) {
                 //if no rigth small, insert -1
                l[i] = -1;
            } else {
                //else insert, peek(next small)
                System.out.println(s.isEmpty()+ " hi " +arr[s.peek()]);
                l[i] = s.peek();
            }

            s.push(i);
        }
       
        // find max rectangular area

        int max_area = 0;
        for (int i = 0; i<arr.length; i++) {
            System.out.println("i = " + i + " right " + r[i] + " left " + l[i]);
            int curr_area = arr[i] * (r[i] - l[i] - 1); 
            max_area = Math.max(max_area, curr_area);
        }

        System.out.println(max_area);
    }

    //O(n^3)
    public static void max_area(int[] arr) {
        int curr_max_area = 0;
        for(int i = 0; i<arr.length; i++) {
            
            for(int j = i; j<arr.length; j++) {  
                int curr_min = arr[i];

                for(int k = i; k<=j; k++){
                    if(curr_min>arr[k]){
                        curr_min = arr[k]; 
                        // System.out.println(curr_min + " curr min");

                    }                    
                }     

                curr_max_area = Math.max(curr_min*(j-i+1), curr_max_area);
                // System.out.println(curr_max_area + " curr max");

            }
        }
        System.out.println(curr_max_area);
    }

    public static void main(String[] args) {
        // int[] arr = {5};
        // int[] arr = {2, 1, 5, 6, 6 ,2, 3, 6};
        // int[] arr = {1, 2, 3};
        // int[] arr = {2, 4, 3};
        // int[] arr = {5, 4, 3, 2, 1};
        // int[] arr = {2, 1, 5, 6, 2, 3};
        // int[] arr = {4, 3, 3, 3};
        int[] arr = {1, 4, 4};

        
        
        // max_area(arr);
        max_area2(arr);
    }

    
}
