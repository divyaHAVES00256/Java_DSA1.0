

public class Practice {
    //1) number of 7
    public static void ques1(int mat[][], int key) {
        int count = 0; 
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (key == mat[i][j]) {
                    count++;
                }
            }
        }
        System.out.println("NO. of 7's " + count);
    }

    //2)sum of 2nd row
    public static void ques2(int mat[][], int r) {
        int sum = 0; 
        for (int i = 0; i < mat[0].length; i++) {
            // System.out.println("mat : " + mat[r][i]);
            sum += mat[r][i];
            // System.out.println("Sum of 2nd row : " + sum);
        }
        System.out.println("Sum of 2nd row : " + sum);
    }

    //3)transpose
    public static void ques3(int mat[][]) {
        int trans[][] = new int[mat[0].length][mat.length]; // transpose matrix
         
        for (int i = 0; i < trans.length; i++) {
            for (int j = 0; j < trans[0].length; j++) {
                trans[i][j] = mat[j][i]; 
            }
        }

        for (int i = 0; i < trans.length; i++) { 
            for (int j = 0; j < trans[0].length; j++) {
                System.out.print(" " + trans[i][j]);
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

        // System.out.println("Before transpose");
        // for (int i = 0; i < matrix.length; i++) { 
        //     for (int j = 0; j < matrix[0].length; j++) {
        //         System.out.print(" " + matrix[i][j]);
        //     }
        //     System.out.println();
        // }

        // System.out.println("After transpose");
        // ques3(matrix);

        // for (int i = 0; i < matrix.length; i++) { 
        //     for (int j = 0; j < matrix[0].length; j++) {
        //         System.out.print(" " + matrix[i][j]);
        //     }
        //     System.out.println();
        // }

        // ques1(mat, 7);

        // ques2(mat, 1);
    }
}