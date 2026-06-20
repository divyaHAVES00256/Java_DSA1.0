public class arrsrch{
    //linear search..
    public static int linear_search(int array[], int key){
        for (int i = 0; i < array.length; i++){
            if (array[i]==key){
                return i;
            }
        }
        return -1;
    }

    //binary search..
    
    public static int binary_search(int array[],int key){
        int lb = 0, ub = array.length-1, mid;
        while (lb <= ub){
            mid = (lb+ub)/2;
            if(array[mid]==key){
                return mid;
            } else if(array[mid]<key){
                lb = mid+1;
            } else {
                ub = mid -1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4};
        System.out.println(binary_search(arr, 4));
    }
}