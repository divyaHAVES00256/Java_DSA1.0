public class array {
    
    public static void ques3(int mat[][]) {
        int trans[][] = new int[mat[0].length][mat.length]; // transpose matrix
         
        for (int i = 0; i < trans.length; i++) {
            for (int j = 0; j < trans[0].length; j++) {
                trans[i][j] = mat[j][i]; 
            }
        }
        //print transpose matrix
        for (int[] tran : trans) { 
            for (int j = 0; j < trans[0].length; j++) {
                System.out.print(" " + tran[j]);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] matrix = {
            // {4, 7, 8},
            // {9, 6, 3}
            { 10, 20, 30, 40},
            { 15, 25, 35, 45},
            { 27, 29, 37, 48},
            { 30, 33, 39, 50},
            {31, 34, 42, 60}  
        };

        System.out.println("Before transpose");
        for (int[] matrix1 : matrix) { 
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(" " + matrix1[j]);
            }
            System.out.println();
        }

        System.out.println("After transpose");
        ques3(matrix);
    }
}