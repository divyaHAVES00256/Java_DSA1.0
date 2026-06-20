public class selectionsort{
    public static void selectionSORT(int array[]){
        int n = array.length;
        for (int i = 0; i < n-1; i++) {//from 0 to n-2

            int min = i;
            for (int j = i+1; j < n; j++ ) { //from i to n-1
                if (array[j] < array[min]) { // swap j to i
                    min = j;   
                }
            }

            int temp = array[min];
            array[min] = array[i];
            array[i] = temp; 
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
        int array[] = {0,5,4,1,3,2};
        selectionSORT(array);
    }

}