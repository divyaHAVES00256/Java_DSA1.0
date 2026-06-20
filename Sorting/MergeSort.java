public class MergeSort {
    public static void print(int [] arr) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void mergeSort(int[] arr, int si, int ei) {
        // base case 
        if (si >= ei) {
            return;
        }
        // work
        int mid = si + (ei -si)/2;

        mergeSort(arr, si, mid);// left array sort
        mergeSort(arr, mid + 1, ei); // right array sort

        merge(arr, si, mid, ei); // merge sorted left and right array
    }

    public static void merge(int[] arr, int si, int mid, int ei) {
        // temporary array
        int [] tempArr = new int[ei-si+1];
        
        int i = si; // Pointer for the left half
        int j = mid + 1; // Pointer for the right half
        int k = 0; // Pointer for the merged array

        while(i <= mid && j <= ei) {
            if(arr[i] < arr[j]) { // left is small
                tempArr[k] = arr[i];
                i++;
            } else { // right is small
                tempArr[k] = arr[j];
                j++;
            } 
            k++;
        }

        // leftover left
        while (i <= mid) {
            tempArr[k++] = arr[i++];
            // tempArr[k] = arr[i];
            // i++;
            // k++;
        }

        // leftover right
        while (j <= ei) {
            tempArr[k++] = arr[j++];
        }

        //copy tempArr in arr
        for (k=0, i=si; k < tempArr.length; k++, i++) {
            arr[i] = tempArr[k];
        }
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 2, 7, -1, 0};
        mergeSort(arr, 0, arr.length - 1);

        print(arr);
    }
}
