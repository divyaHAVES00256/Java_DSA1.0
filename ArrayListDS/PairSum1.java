
import java.util.Arrays;
//find if any possible pair sum  equals to target in a non decreasing sorted arr :two sum problem
public class PairSum1 {
    // bruteforce O n^2
    public static boolean targetSum(int[] arr, int tar){
        // int ctar = tar;
        for(int i = 0; i<arr.length-1; i++) {
            for(int j = i+1; j<arr.length; j++) {
                if(arr[i]+arr[j] == tar) {
                    return true;
                }
            }
        }
        return false;
    }

    //binary search O nlogn
    public static int[] targetSum2(int[] arr, int tar){
       
        for(int i = 0; i<arr.length; i++) {
            int l = i+1,r = arr.length-1;
            int tar2 = tar-arr[i];
            while(l<=r) {
                int mid = l+(r-l)/2;
                if(arr[mid] == tar2) {
                    return new int[]{i,mid};
                } else if(arr[mid] < tar2) {
                    l = mid+1;
                } else {
                    r = mid-1;
                }
            }
        }

        return new int[]{-1,-1};
    }

    

    //two pointer O n
    public static int[] targetSum3(int[] arr, int tar){
        int l = 0,r = arr.length-1;
        while(l<r) {
            if(arr[l]+arr[r] == tar) {
                return new int[]{l,r};
            } else if(arr[l]+arr[r] < tar) {
                l++;
            } else {
                r--;
            }
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        // int[] arr = {1,2, 3, 7, 11, 15};
        int[] arr = {2,3,4};
        int target = 6;

        System.out.println(targetSum(arr, target));

        int[] res = targetSum2(arr, target);
        System.out.println(Arrays.toString(res));
        System.out.println(Arrays.toString(targetSum3(arr, target)));
        
    }
}
