public class NQueens {
    //count and print total ways to solve n queen problem 
    public static int  count = 0;
    //print board
    public static void printBoard(char [][] board) { //n^2
        System.out.println("=====");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    //check whetheer the cell is safe or not(3n)
    public static boolean isSafe(char [][] board, int row, int col) {
        //verticle
        for(int i = row-1; i >= 0 ; i--) { //n
            if(board[i][col] == 'Q') return false;
        }

        //diagonal left 
        for (int i= row-1,j = col-1; i >= 0 && j >= 0; i--, j--) { //n
            if(board[i][j]=='Q') return false;
        }

        //right diagnol
        for(int i = row-1, j = col+1; i>=0 && j<board.length; i--, j++) { //n
            if(board[i][j] == 'Q') return false;
        }

        //else
        return true;
    }
    //if safe then place the queen n!
    public static void nQueen(char[][] board, int row){
        if(row == board.length){ //base
            count++; // count ways
            printBoard(board);//print the correct board
            return ;
        }
         // place the qween at row and jth colounm
        for(int col=0; col<board.length; col++){
            //if isSafe is true or that cell is safe then place the queen 
            if(isSafe(board, row, col)) {
                board[row][col]='Q'; //place the queen
                nQueen(board, row+1); //fun call for next row
                board[row][col]='X';//backtrack : unplace the queen
            }
        }
    }

    public static void main(String[] args) {
        int n = 6;
        char board[][] = new char[n][n];
        for (int i = 0; i < n; i++) { //n^2
            for (int j = 0; j < n; j++) {
                board[i][j]='X';
            }
        }
        
        nQueen(board, 0);
        System.out.println("count : " + count);

        if(count > 0) {
            
        } else {
            System.out.println("No solution ");
        }
        
    }
}
