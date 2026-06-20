import java.util.*;
//find if any possible pair sum  equals to target in a rotated array : two sum problem
public class PairSum2 {
    // 1 modified binary search(works in sorted array too) : O(nlogn)
    public static int[] pairSum(int[] arr, int tar) {
        
        for(int i = 0; i < arr.length; i++) {
            int tar2 = tar - arr[i];
            int l = i+1, r = arr.length-1;

            //find the tar2 in rotated arr;
            while(l <= r) {
                int mid = l + (r-l)/2;
                if(tar2 == arr[mid]) {
                    //tar2 is mid
                    return new int[] {i, mid}; //pair found
                } else if(arr[l] <= arr[mid]) {
                    //mid on l1
                    if(arr[l] <= tar2 &&  tar2 < arr[mid]) {
                        r = mid-1;
                    } else {
                        l = mid+1;
                    }

                } else {
                    //mid on l2
                    if(arr[mid] < tar2 && tar2 <= arr[r]) {
                        l = mid+1;
                    } else {
                        r = mid-1;
                    }
                }

            }
        }
        return new int[] {-1,-1}; //no pair found

    }

    //2a two pointer technique : O(2n)
    public static int[] pairSum2(int[] arr, int tar) {
        int max = Integer.MIN_VALUE;
        int piv = 0; //max num ie last ele in normal arr
        for(int i = 0; i<arr.length; i++) {
            if(arr[i]>max){
                max = arr[i];
                piv = i;
            }
        }
        
        int lp = piv, rp = piv+1;
        while(lp != rp) {
            //rotate lp (start from end(arr.len-1))
            if(arr[lp]+arr[rp] != tar && lp == 0){
                lp=arr.length-1;
            }

            //rotate rp (start from initial(0))
            if(arr[lp]+arr[rp] != tar && lp == arr.length-1){
                rp=0;
            }

            //check pairs
            if(tar==arr[rp]+arr[lp]){
                return new int[] {lp, rp};
            } else if (arr[rp]+arr[lp] < tar) {
                rp++;
            } else {
                lp--;
            }
        }

        return new int[] {-1, -1};
    }
    //2b two pointer technique : O(n)
    public static int[] pairSum3(int[] arr, int tar) {
        int piv = -1;
        int n = arr.length;
        //breaking point
        for(int i = 0; i< arr.length-1; i++) {
            if(arr[i] > arr[i+1]) {
                piv = i;
                break;
            }
        }
        //target find
        int rp = piv, lp = piv+1;
        
        while(lp!=rp){
            if(arr[lp]+arr[rp] == tar){
                return new int[] {lp, rp};
            } else if (arr[lp]+arr[rp] < tar) {
                lp = (lp+1)%n;
            } else {
                rp  = (rp+n-1)%n;
            }
        }

        return new int[] {-1, -1};
    }


    public static void main(String[] args) {
        //rotated arraylist
        int[] arr = { 10, 19, 6, 8, 9};
        int target = 18;
        
        int[] res1 = pairSum(arr, target);
        System.out.println(Arrays.toString(res1));

        int[] res2 = pairSum2(arr, target);
        System.out.println(Arrays.toString(res2));

        int[] res3 = pairSum3(arr, target);
        System.out.println(Arrays.toString(res3));




    }
}
