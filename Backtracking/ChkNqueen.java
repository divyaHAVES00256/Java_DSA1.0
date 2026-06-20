public class ChkNqueen {
    //chevk if solution exist if yes print any one solution
    //print thre board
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
    public static boolean nQueen(char[][] board, int row){
        if(row == board.length){ //base
            return true;
        }
         
        for(int col=0; col<board.length; col++){
            if(isSafe(board, row, col)) {
                board[row][col]='Q';

                if(nQueen (board, row+1)){
                    return true;
                }
                
                board[row][col]='X';
            }
        }

        return false;
    }
    

    public static void main(String[] args) {
        int n = 6;
        char board[][] = new char[n][n];
        for (int i = 0; i < n; i++) { //n^2
            for (int j = 0; j < n; j++) {
                board[i][j]='X';
            }
        }
        
        if(nQueen(board, n)){
            printBoard(board);
        } else {
            System.out.println("No Possible Solution");
        }
        
    }
}
