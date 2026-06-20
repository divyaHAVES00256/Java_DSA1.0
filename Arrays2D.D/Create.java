import java.util.*;

public class Create{
    public static boolean  findKey(int matrix[][], int key) {
        int n = matrix.length, m = matrix[0].length;

        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < m; j++) {
               if (matrix[i][j] == key) {
                    System.out.println("Key found at: ("  + i + " " + j + " )");
                    return true;
               }
            }
        }
        return false;
    }
    public static void main(String args[]) {
        int matrix[][] = new int[3][4];
         int n = matrix.length, m = matrix[0].length;
        
        //take inputs
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter elements of the 3x4 matrix:");
        for (int i = 0; i < n; i++) { 
            for (int j = 0; j < m; j++) {
                matrix[i][j] = scan.nextInt();
            }
        }

        //print 2d array
        for (int i = 0; i < n; i++) {
            
            for (int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // for new line after every row inputs.. 
        }

        System.out.print("Enter key to find: ");
        int key = scan.nextInt();

        findKey(matrix, key);
    } 

    
       
}