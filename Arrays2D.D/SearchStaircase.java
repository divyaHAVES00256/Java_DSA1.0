import java.util.*;
public class  SearchStaircase{
    public static int [] SearchKey(int matrix[][], int key) {
        int n = matrix.length, m = matrix[0].length;
        int cols = m-1;
          
        int r = 0;
        while (cols >= 0 && r < n) {
            int num = matrix[r][cols];
            if (num == key) {
               return new int[] {r, cols};
            }
            else if (num < key) {
                r++; // Move down
            }
            else{
                cols--; // Move left
            }
        }
        return new int[] {-1, -1};    
    }

    public static void main(String [] args) {
        int[][] matrix = {
            { 10, 20, 30, 40},
            { 15, 25, 35, 45},
            { 27, 29, 37, 48},
            { 30, 33, 39, 50},
            {31, 34, 42, 60}  
        };
        
        int n = matrix.length, m = matrix[0].length;
        //print 2d array
        for (int i = 0; i < n; i++) { // rows
            for (int j = 0; j < m; j++) { // coloumns
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // for new line after every row inputs.. 
        }
        
        System.out.println("Key you want to fnd : " );
        Scanner sc = new Scanner(System.in);
        int key = sc.nextInt();

        int [] result = SearchKey(matrix,key);

        if (result[0] != -1) {
            System.out.println("Found at : (" + result[0] + ", " + result[1] + ")");
        }
        else {
            System.out.println("Key not found");

        
        }
    }
}