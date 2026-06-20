public class InversionCount {
    //1)brute force
    public static int inversionCount(int [] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    count++;
                }
            }
        }
        return count;
    }

    //2) using modified merge sort
    public static int countInversionMergeSort(int[] arr, int si, int ei) { 
        // work
        int invCount = 0;
        if (si < ei) {
            int mid = si + (ei -si)/2;
            invCount += countInversionMergeSort(arr, si, mid); // left array
            invCount += countInversionMergeSort(arr, mid + 1, ei); // right array
            invCount += merge(arr, si, mid, ei); // merge left n right
        }
        
        return invCount;
    }

    public static int merge(int[] arr, int si, int mid, int ei) {
        // temporary array
        int [] tempArr = new int[ei-si+1];
        int invCount = 0;
        
        int i = si; 
        int j = mid + 1; 
        int k = 0; 

        while(i <= mid && j <= ei) {
            if (arr[j] < arr[i]) { // right is small
                tempArr[k++] = arr[j++];
                invCount += (mid+1-i);

            } else { // left is small
                tempArr[k++] = arr[i++];
            }
        }

        // leftover left
        while (i <= mid) {
            tempArr[k++] = arr[i++];
        }

        // leftover right
        while (j <= ei) {
            tempArr[k++] = arr[j++];
        }

        //copy tempArr in arr
        for (k=0, i=si; k < tempArr.length; k++, i++) {
            arr[i] = tempArr[k];
        }

        return invCount;
    }

    public static void main(String[] args) {
        int[] arr = {3, 3, 3, 4, 1};
        // System.out.println(inversionCount(arr));

        System.err.println("Total Inversion Counts : " + countInversionMergeSort( arr, 0, arr.length-1));


    }
}
