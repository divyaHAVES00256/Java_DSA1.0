public class MajorityElement {
    //1)brute force => works for both -ve & +ve values in array TC:O(n^2) SC:O(1)
    public static int majorityElement(int[] num) {
        int majorityCount = num.length/2;
        for(int i =0; i<num.length; i++){
            int count = 0;
            for(int j = 0; j<num.length; j++){
                if(num[i] == num[j]) {
                    count++;
                }
            }

            if(majorityCount<count) {
                return num[i];
            }
        }
        return -1;
    }

    //2)better : using frequency array => only +ve values in array TC:O(n+max) SC:O(max)
    public static int maxEle(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
    public static int majorityElement2(int[] arr) {
        int max = maxEle(arr);
        int freqArr[] = new int[max+1];
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            freqArr[num]++;
        }
        
        for (int i = 0; i < freqArr.length; i++) {
            if (freqArr[i] > arr.length / 2) {
                return  i;
            } 
        }

        return -1;
    }

    //3) best : using Boyer-Moore Majority Vote algo(assuming majority ele is always present)
    public static int majorityElement3(int[] arr) {
        int res = 0, count = 0;
        for(int num : arr) {
            if (count == 0) {
                res = num;
            } 
            count += (num == res) ? 1 : -1; 
            System.err.println("i " + num + " res " + res + " count " + count);

            // if (res == num) {
            //     count++;
            // } else {
            //     count--;
            // }
        }
        return res;
    }

    //4) maam : divide and conquer 

    private static int countInRange(int[] nums,int num,int lo,int hi) {
        int count=0;
        for(int i=lo;i<=hi;i++) {
            if(nums[i] == num) {
                count++;
                // System.out.println("i " + i + " num " + num + " count " + count);
            }
        }
        return count;
    }
    public  static int majorityElementRec(int[] nums, int lo, int hi) {
        // base case; the only element in an arrayof size 1 is the majority element.
        if(lo==hi) {
            // System.out.println("lo " + lo + " hi " + hi);
            return nums[lo];
        }
        // recurse on left and right halves of thisslice.
        int mid= (hi-lo)/2+lo;
        int left = majorityElementRec(nums,lo,mid);
        int right = majorityElementRec(nums,mid+1,hi);
        
        // if the two halves agree on the majorityelement, return it.
        if(left==right) {
            return left;
        } 
        // otherwise, count each element and returnthe "winner".
        else {
            int leftCount = countInRange(nums,left,lo,hi);
            
            int rightCount = countInRange(nums,right,lo,hi);
            
            return leftCount > rightCount ? left : right;
        }
    }
    public static int majorityElement4(int[] nums) {
        return majorityElementRec(nums,0,nums.length-1);
    }

    public static void main(String[] args) {
        int[] num = {3, 2, 3, 3};
        
        // System.out.println("Majority Element is : " + majorityElement(num));
        // System.out.println(majorityElement2(num));

        // System.out.println(majorityElement3(num));
        System.out.println(majorityElement4(num));

    }
}
