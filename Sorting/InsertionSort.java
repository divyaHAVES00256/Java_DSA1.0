public class InsertionSort {
    //m1) for loop
    public static void insertionSort(int[] arr) {
        int n = arr.length;
       
        for (int i = 1; i < n; i++) {

            int temp = arr[i];
            //with this we will find correct index (j) of the ith element
            int j = i-1;
            for (; j >= 0; j--) {
                if (temp < arr[j]) { //shift
                    arr[j+1] = arr[j];
                }
                else { // stop
                    break;
                }
            }

            arr[j+1] = temp; // copy the ith element to its right place (j)
            
        }

        printArray(arr);

    }

    //m2) while loop

    public static void insertionsort(int[] arr) {
        int n = arr.length;
       
        for (int i = 1; i < n; i++) {

            int temp = arr[i];
            //with this we will find correct index (j) of the ith element
            int j = i-1;
            while( j >= 0) {
                if (temp < arr[j]) { //shift
                    arr[j+1] = arr[j];
                }
                else { // stop
                    break;
                }

                j--;
            }

            arr[j+1] = temp; // copy the ith element to its right place (j)
            
        }

        printArray(arr);
    }

    

    // Helper method to print the array
    private static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++){
            System.out.print(" " + array[i]);
        } 
    }

    public static void main(String[] args) {
        int[] arr = {5,4,1,3,2,-9,0,-76,9};
        insertionSort(arr);
        
    }

    
}
