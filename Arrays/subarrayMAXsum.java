
public class subarrayMAXsum{
    //m1) BRUTE FORCE..
    /*

    public static void MAXsubarrays(int array[]){
        int total_subarrays=0;
        // int curr_subarray_sum = 0;
        int subarray_max_sum = Integer.MIN_VALUE;
        
        for (int i = 0; i < array.length; i++ ) {

            for (int j = i; j < array.length; j++) {
                int curr_subarray_sum = 0;
                for (int k = i; k <= j; k++) {
                    curr_subarray_sum += array[k];
                }
                if (subarray_max_sum>curr_subarray_sum){
                    subarray_max_sum = curr_subarray_sum;
                }

                System.out.print(" ");
                System.out.print(curr_subarray_sum);
                total_subarrays++;     
            }
            // System.out.print(max);
            System.out.println( );
        }
        System.out.println("Max sum subarray : " + subarray_max_sum);
        System.out.println("Total Subarrays : " + total_subarrays);
    }
    /*

    //m2) PREFIX SUM.. o n^2
/*
    public static void prefixSUMsubarray(int array[]){
        // int curr_sum = 0;
        int max_sum = Integer.MIN_VALUE;

        //create prefix sum..
        int prefix_array[] = new int[array.length];
        prefix_array[0] = array[0];
        for (int i = 1; i < array.length; i++){
            prefix_array[i] = prefix_array[i-1] + array[i];
        }

        // find maximum subarray from starting (i) and ending index (j) of prefix array..
        for (int i = 0; i < array.length; i++) {
            for (int j = i; j < array.length; j++) {
                int curr_sum = i == 0 ? prefix_array[j] : prefix_array[j] - prefix_array[i-1];
                
                if(max_sum < curr_sum) {
                    max_sum = curr_sum;
                }
            }
        }
        System.out.println("Max sum subarray : " + max_sum);    
    }
*/
    //m3)KADANE's ALGORITHEM.. o n
/*
    //Special case in kadane's algorithm..
        //check whether all values are negative or not
    public static boolean special_case(int array[]){
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 0) { //ek bhi num +ve then return false else true(if u write otherway around the code will not work ie return true in if condition)
                return false;
            }
        }
        return true;
    }
        //smallest negative number fnctn the special case else call kadanes
    public static void MAXsumkadanes(int array[]) {
        int max = Integer.MIN_VALUE;
        boolean check_neg = special_case(array);
        if (check_neg == true) {
            for (int i = 0; i < array.length; i++) {
                if (max < array[i]) {
                    max = array[i];            
                }
            }
            System.out.println("Max sum : " + max);
        } else {
            kadanes(array);
        }
        
    }

*/
    // Kadane's algorithm..
    public static void kadanes(int array[]){
        //if all the num -ve use the special case..
        
        //kadane's algorithm..
        int curr_sum = 0, max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            //current sum find
            curr_sum += array[i];

            if ( curr_sum < 0) {
                curr_sum = 0;
            }
            System.out.println("curr " + curr_sum + " max " + max_sum );

            //max sum find     
            max_sum = Math.max(max_sum, curr_sum);
            
        }
        System.out.println("Max sum : " + max_sum);         
    }

    //more omptimization in kadanes(it covers all neg case too)
    public static int maxSubArray(int[] nums) {
        int cm = 0;
        int sum = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++) {
            // cm += nums[i];

            // if(cm<0){
            //     cm = 0;
            // }
            System.out.println("cm " + cm + " max " + sum);
            cm = Math.max(nums[i], cm+nums[i]);
            sum = Math.max(cm, sum);
        }

        return sum;
    }

    
    public static void main(String agrs[]){   
        
        // int arr[] = {2,5,-7,10,-12,-14,2,8,-4,9,1,-20};
        // int arr[] = {2,4,6,8,10};
        // int arr[] = {-12,-2,-8,-11,-7};
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        // MAXsumkadanes(arr);
        kadanes(arr);
        
    }
} 