
public class CountFreq{

    public static void CountArray(int[] arr) {
        // Find the maximum value in the array to set the size of frequency array
        int maxNum = maxEle(arr);

        // Create a frequency array with size maxValue + 1 (to include maxValue)
        int freqArr[] = new int[maxNum+1];

         // Count frequencies
        for (int num : arr) {
            freqArr[num]++;
        }
        
        // print element and frequency whose fequency is greater than 0
        for (int i = 0; i < freqArr.length; i++) {
            if (freqArr[i] > 0) {
                System.out.println("Element: " + i + ", Frequency: " + freqArr[i]);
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
        int[] arr = {0,1,5,6,5,9,0};
        CountArray(arr);
        
    }

    
}
