public class RecursionBasics {
    // decreasing order
    public static void printNum(int n) {
        //base case 
        if (n == 1) {
            System.out.println(n);
            return;
        }
        // fuction call itself
        System.out.print(n + " ");
        printNum(n-1);
    }

    //increasing order
    public static void printNum2(int m, int n) {
        //base case 
        if (m == n) {
            System.out.println(n);
            return;
        }
        // fuction call itself
        System.out.print(m + " ");
        printNum2(m+1 , n);
        
    }

    public static void printNum2b(int n) {
        //base case 
        if (n == 1) {
            System.out.print(n + " ");
            return;
        }
        // fuction call itself
        printNum2b(n-1);
        System.out.print(n + " ");    
    }

    

    public static void main(String[] args) {
        int [] arr = {9,0,5,8};
        
    }
}