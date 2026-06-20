
public class SpiralPrint{
    public static void spiralPrint(int matrix[][]) {
        int n = matrix.length, m = matrix[0].length;
        int sr = 0, sc = 0, er = n-1, ec = m-1;

        while ( sc <= ec && sr <= er) {
            //top (col changes)
            for (int i = sc; i <= ec; i++){
                System.out.print(" " + matrix[sr][i] );
                // sr++;
            }

            //right rows
            for (int i = sr+1; i <= er; i++){
                System.out.print(" " + matrix[i][ec] );
                // ec--;
            }
           
            //bottom col
            for (int i = ec-1; i >= sc; i--){
                if(sr == er) { // horizotal
                    break;
                }
                System.out.print(" " + matrix[er][i] );
                // er--;
            }
        
            //left rows
            for (int i = er-1; i >= sr+1; i--){
                if(sc == ec) { // vertical
                    break;
                }
                System.out.print(" " + matrix[i][sc] );
                // sc++;
            }
            sc++;
            sr++;
            ec--;
            er--;
        }
    }
    public static void main(String args[]) {
        
        int[][] matrix = {
            { 1, 2, 3, 20, 1},
            { 5, 6, 7, 21, 2},
            { 9, 10, 11, 22, 3},
            {13, 14, 15, 23, 4},
            {17, 18, 19, 25, 24} ,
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

        System.out.println("Spiral printing");
        spiralPrint(matrix);
    } 

    
       
}