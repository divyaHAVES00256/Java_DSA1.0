public class ChangeArray {
    public static void printarr(int [] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void chnArr(int [] arr, int i , int val) {
        if(i==arr.length) {
            printarr(arr);//{1,2,3,4,5}
            return;
        }
        arr[i] = val;
        chnArr(arr, i+1, val+1);//call fun

        arr[i] = val-2; // backtrack
    }
    public static void main(String[] args) {
        int [] arr = new int[5];
        chnArr(arr, 0, 1);
        printarr(arr);// {-1, 0, 1, 2, 3}
        
    }
}
