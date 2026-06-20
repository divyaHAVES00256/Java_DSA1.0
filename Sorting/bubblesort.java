public class bubblesort{

//optimized bubble sort using swap boolean variable : tc is best here is O(n) otherwise O(n^2) 
    public static void bubbleSORT(int array[]){
        int n = array.length;
        for (int i = 0; i < n-1; i++) {
            boolean swap = false; // initially no swap is done
            for (int j = 0; j < n-1-i; j++ ) {
                if (array[j] > array[j+1]) {
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    swap = true; //swap has occurred
                }
            }
            // If no elements were swapped, the array is sorted
            if (swap == false ){
                break;  
            }
        }
        // Print sorted array
        printArray(array);
    }

    // Helper method to print the array
    private static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++){
            System.out.print(" " + array[i]);
        } 
    }

    public static void main(String[] args) {
        int array[] = {11,2,33,4,51,5,6,7,0};
        bubbleSORT(array);
    }

}