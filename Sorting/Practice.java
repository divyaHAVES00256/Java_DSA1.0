
public class Practice {

    public static void CountArray(int[] arr) {
        // find max num
        int maxNum = maxEle(arr);

        // frequency array with size maxnum+1
        int freqArr[] = new int[maxNum+1];

        // Count frequencies
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            if (num < 0) {
                System.out.println("Negative numbers are not allowed.");
                return; // Early exit for negative numbers
            }
            freqArr[num]++;
        }

        //print sorted array
        int n = freqArr.length;
        for (int i = n-1; i >= 0; i--) {
            if (freqArr[i] > 0) {
                for (int j = 0 ; j < freqArr[i]; j++) {
                    System.out.print(" " + i);
                }
            }
        }
    }

    //find max element..
    public static int maxEle(int array[]) {
        int max = array[0];
        for (int num: array) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {1,1,1,5,5,2,3,4,4,4,4,4};
        CountArray(arr);
        
    }

    
}
