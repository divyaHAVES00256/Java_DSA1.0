public class Occurence {
    //fisrt occrance of the element in an array..
    public static int firstOccur1(int [] arr, int n) {
        for (int idx = 0; idx < arr.length; idx++) {
            if (arr[idx] == n) {
                return idx;
            }  
        }
        return -1;
    }
    // use recurrsion
    public static int firstOccur2(int [] arr,int i, int num) {
        if(i == arr.length) {
            return -1;
        }
        if(arr[i] == num) {
            return i;
        }
        return firstOccur2(arr, i+1, num);
    }

    //last occurance of the element in an array..
    public static int lastOccur1(int [] arr, int n) {
        for (int idx = arr.length-1; idx >= 0; idx--) {
            if (arr[idx] == n) {
                return idx;
            }  
        }
        return -1;
    }

    //use recursion
    public static int lastOccur2(int [] arr,int i, int num) {
        if(i == -1) {
            return -1;
        }
        if(arr[i] == num) {
            return i;
        }
        return lastOccur2(arr, i-1, num);     
    }

    //maam
    public static int lastOccur3(int [] arr,int i, int num) {
        if(i == arr.length) {
            return -1;
        }
        int idx = lastOccur3(arr, i+1, num);

        if(arr[i] == num && idx == -1) {
           return i;
        }
        return idx;
    }

    public static void main(String[] args) {
        int arr[] = {1,9,0,7,0,8,9};
        // System.out.println(firstOccur2(arr, 0, 0));

        System.out.println(lastOccur1(arr, 0));
        System.out.println(lastOccur2(arr, arr.length-1, 0));
        System.out.println(lastOccur3(arr, 0, 0));

    }
}
