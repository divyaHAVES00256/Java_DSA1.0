
public class subarraysANDpairs{
    //2)subarrays and total subarrays and sum of subarray..
    
    /*
    public static void subarrays(int array[]){
        int total_subarrays=0;
        
        for (int i = 0; i < array.length; i++ ) {
            for (int j = i; j < array.length; j++) {
                int sum = 0;
        
                for (int k = i; k <= j; k++) {
                    sum += array[k];
                    // System.out.print(" " + array[k]); //comment sum syntaxes to get (only) subarrays 
                }
                System.out.print( " ");
                System.out.print(sum);
                total_subarrays++; 
                
            }
            System.out.println( );

        }
        System.out.println("Total Subarrays : " + total_subarrays);
    }
    */
    

    //1)pairs in array and total pairs..
   /*
   //m1
    public static void pair_arr(int arr[]){
        int total_pairs = 0;
        for (int i = 0; i < arr.length-1; i++) { // n-1
            for (int j = arr.length-1; j > i; j--){ // from n-1 down to 1
                System.out.print("("+arr[i]+","+arr[j]+") " );   
                total_pairs++;         
            }
            System.err.println();
            
        }
        System.out.println("total pairs = "+total_pairs);
        
    }
    //m2
    public static void arrayPairs(int arr[]) {
        int total_pairs = 0;
        for (int i = 0; i < arr.length; i++) { //n
            for (int j = i+1; j < arr.length; j++){ // from n-1 down to 1
                System.out.print("("+arr[i]+","+arr[j]+") " );   
                total_pairs++;         
            }
            System.out.println();
            
        }
        System.out.println("total pairs = "+total_pairs);
    }
    */
    
    
    public static void main(String agrs[]){   
        
        // int arr[] = {2,4,6,8,10};
        // subarrays(arr);
    }
} 