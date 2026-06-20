public class PermutationArray {
    //we are assing we have disdinct elementsin thearray
    
    //array
    public static void calPer2(int [] arr, int idx) {
        //base
        if (idx>=arr.length) {
            for(int num : arr) {
                System.out.print(num + " ");
            }
            System.out.println();
            // System.out.println(Array.toString(arr));
            return;
        }
        for (int i = idx; i < arr.length; i++) {
            // swap(str, idx, i); //swap
            swap(arr, idx, i);

            calPer2(arr, idx+1);
            
            // swap(str, idx, i); //unswap
            swap(arr, idx, i);
        }
    }
    static void swap(int[] arr, int x, int y) {
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    
    
    public static void main(String[] args) {
        int[] arr = {1, 2};
        calPer2(arr, 0);
    }
    
}
