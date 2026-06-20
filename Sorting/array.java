
public class array {

    public static void CountArray(int[] arr) {
        // Find the maximum value in the array to set the size of frequency array
        int maxNum = maxEle(arr);

        // Create a frequency array with size maxValue + 1 (to include maxValue)
        int freqArr[] = new int[maxNum+1];

        // Count frequencies
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            freqArr[num]++;
        }

        for (int i = 0; i < freqArr.length; i++) {
            if (freqArr[i] > 0) {
                for (int j = 0 ; j < freqArr[i]; j++) {
                    System.err.print(" " + i);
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
        int[] arr = {1,4,1,3,2,4,3,7};
        CountArray(arr);
        
    }

    
}
