public class Search {

//m1   binary method
/*
public static int[] SearchKey(int matrix[][], int key) {
        // using binary search row wise..

        int n = matrix.length, m = matrix[0].length;
        int ub, lb;

        for (int i  = 0; i < n; i++){
            lb = 0;
            ub = m -1;
            int mid;
            while (lb <= ub) {
                mid = (ub + lb)/2;
                if (matrix[i][mid]==key) {
                    return new int[] {i, mid};
                }

                if (matrix[i][mid]<key) {
                    lb = mid + 1;
                }
                else {
                    ub = mid - 1;
                }
            }
        }
        return new int[] {-1, -1};    
    }  */

//    m2) linear method
    /*

    public static boolean searchKey(int matrix[][], int key) {
        int n = matrix.length, m = matrix[0].length;

        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < m; j++) {
               if (matrix[i][j] == key) {
                    System.out.println("Key found at: ("  + i + ", " + j + ")");
                    return true;
               }
            }
        }
        System.out.println("Key not found");
        return false;
    }
`
    */

   
    public static void main(String [] args) {
        int[][] matrix = {
            { 1, 2, 3, 20},
            { 5, 6, 7, 21},
            { 9, 10, 11, 22},
            {13, 14, 15, 23},
            {17, 18, 19, 25} ,
            // {20,21,22}  
        };
        
        int n = matrix.length, m = matrix[0].length;
        //print 2d array
        for (int i = 0; i < n; i++) { // rows
            for (int j = 0; j < m; j++) { // coloumns
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // for new line after every row inputs.. 

        }
        //m1
        /*
        int [] result = SearchKey(matrix,20 ); // return this - return new int[] {i, mid}; a array with values i and mid

        if (result[0] != -1) {
            System.out.println("(" + result[0] + ", " + result[1] + ")");
        }
        else {
            System.out.println("Key not found");
        }*/

        //    m2
        // System.out.print(searchKey(matrix, 14));
    

       
    }
}