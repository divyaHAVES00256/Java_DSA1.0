public class QuickSort {
    public static void print(int[] arr) {
        for(int i : arr) {
            System.out.print(i+" ");
        }
        System.out.println();
    }
    public static void quickSort(int[] arr, int si, int ei) {
        if (si >= ei) {
            return;
        }

        // find pivot correct position using partition
        int pi = partition(arr, si, ei);

        //sort left to pivot
        quickSort(arr, si, pi - 1);

        //sort right to pivot
        quickSort(arr, pi+1, ei);
    }

    // partition function to find pivot correct position
    public static int partition(int[] arr, int si, int ei){
        int pivot = arr[ei];
        int i = si-1;// it keeps track of the position of the smaller element than pivot

        for (int j = si; j<ei; j++) {
            if(arr[j]<=pivot) {
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        //swap pivot to correct position
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        //return pivot position
        return i;
    }
    public static void main(String[] args) {
        int[] arr = {3, 9, 8, 2, 5, 3, 1, 4, 7, 3,-1};
        quickSort(arr, 0, arr.length-1);
        print(arr);
    }
}
