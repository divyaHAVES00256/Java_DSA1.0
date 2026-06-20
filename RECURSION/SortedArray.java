public class SortedArray {
    // chk whether the array is sorted or not
    public static boolean chkSortedArray(int[] arr){
        if (arr.length < 2) {
            return true;  
        }
        boolean isAsc = arr[0] < arr[1];
        for (int i = 0; i < arr.length-1; i++) {
            if(isAsc && arr[i] > arr[i+1]){
                return false;
            } else if (!isAsc && arr[i] < arr[i+1]){
                return false; 
            }    
        }
        return true;
    } 
    public static boolean isSortedArr(int[] arr, int i) {
        if(arr.length <= 2) {
            return true;
        }
        //base case
        if (i == arr.length-1) {
            return true;
        }
        //condition
        if (arr[i] > arr[i + 1]) {
            return false;
        }

        return isSortedArr(arr, i+1);
    }
    
    public static void main(String[] args) {
        int arr[] = {1,9,0,7,0,8,9};

    }
}