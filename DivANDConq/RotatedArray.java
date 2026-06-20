public class RotatedArray {
    public static int search1(int[] arr, int key) {
        int ei = arr.length -1, si = 0;

        while (si <= ei) {
            int mid = si + (ei - si) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[si] <= arr[mid]) {
                // mid on l1
                if (arr[si] <= key && key <= arr[mid]) {
                    // left
                    ei = mid -1;
                } else {
                    //right
                    si = mid +1;
                }

            } else {
                //mid on l2
                if (arr[mid] <= key && key <= arr[ei]) {
                    //right
                    si = mid +1;
                } else {
                    //left
                    ei = mid -1;
                }
            }
        }

        return -1;
    }
    //return index of key in rotated aaray using modified binary search recursivly
    public static int search(int[] arr, int key, int si, int ei) {
        //base
        if(si > ei) {
            return -1;
        }
        //worrk
        int mid = si + (ei - si) / 2;
        System.out.println(" " + mid);

        //Case 1 (key is mid)
        if( arr[mid] == key) {
            return mid;
        }

        //Case 2(mid on L1)
        else if (arr[si] <= arr[mid]) {
            //case a (left to mid) 
            if(arr[si] <= key && key <= arr[mid]) {
                return search(arr, key, si, mid-1);
            } else {
                //case b (mid to right)
                return search(arr, key, mid+1, ei);
            }
        }

        //Case 3(mid on L2)
        else {
            //case c (mid to right)
            if(arr[mid] <= key && key <= arr[ei]) {
                return search(arr, key, mid+1, ei);
            } else {
                //case d (left to mid)
                return search(arr, key, si, mid-1);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7,-1, 0, 1, 2};
        System.out.println(search(arr, -1, 0, arr.length-1));
        System.out.println(search1(arr, -1));
        
        // System.out.println(search(arr,5 , 0, arr.length-1));

        // System.out.println(search(arr,6 , 0, arr.length-1));

        // System.out.println(search(arr, 7, 0, arr.length-1));
        // System.out.println(search(arr, 0, 0, arr.length-1));

        // System.out.println(search(arr, 1, 0, arr.length-1));
        // System.out.println(search(arr,2 , 0, arr.length-1));
    }
}
