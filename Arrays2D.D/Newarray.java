public class newarray {
    public static int[] searchKey(int matrix[][], int key) {
        int n = matrix.length, m = matrix[0].length;

        for (int i = 0; i < n; i++) {
            int lb = 0, ub = m - 1, mid;

            while (lb <= ub) {
                mid = (lb + ub) / 2;

                if (matrix[i][mid] == key) {
                    return new int[] {i, mid}; // Return row and column index
                }

                if (matrix[i][mid] < key) {
                    lb = mid + 1;
                } else {
                    ub = mid - 1;
                }
            }
        }
        return new int[] {-1, -1}; // Return -1, -1 if the key is not found
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3, 20},
            {5, 6, 7, 21},
            {9, 10, 11, 22},
            {13, 14, 15, 23},
            {17, 18, 19, 25}
        };

        // Print 2D array
        for (int[] matrix1 : matrix) {
            for (int j = 0; j < matrix1.length; j++) {
                System.out.print(matrix1[j] + " ");
            }
            System.out.println(); // New line after every row
        }

        int[] result = searchKey(matrix, 6);
        if (result[0] != -1) {
            System.out.println("Found at: Row " + result[0] + ", Column " + result[1]);
        } else {
            System.out.println("Key not found");
        }
    }
}
