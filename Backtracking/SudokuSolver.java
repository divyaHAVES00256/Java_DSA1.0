public class SudokuSolver { 
    //print any  oone solution if exists
    static int count = 0; 
    //print sudoku
    public static void printSudoku(int[][] sudoku) {
        System.out.println("+==Solved Sudoku==+");
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                System.out.print(sudoku[i][j] + " ");
            }
            System.out.println();
            
        }
    }
    //Is it safe to place a number in the given position?
    public static boolean isSafe(int[][] sudoku, int r, int c, int dig) {
        //Check the row
        for (int x = 0; x < 9; x++) {
            if(sudoku[r][x]==dig) {
                return false;
            }
        }
        //chk the col
        for (int x = 0; x < 9; x++) {
            if(sudoku[x][c]==dig) {
                return false;
            }
        }

        //chk the grid
        int sr = (r/3)*3;
        int sc = (c/3)*3;
        for (int i=sr; i<sr+3; i++) {
            for (int j=sc; j<sc+3; j++) {
                if(sudoku[i][j] == dig){
                    return false;
                }
            }
        }
        // else return true as it is safe to place the number
        return true;
    }
    //Does solu exist?
    public static boolean sudokuSolve(int[][] sudoku, int r, int c) {
        //Base
        if(r==9) {
            return true; //solu exist
        }

        //Recursion
        //how next row and col called
        int nextr = r, nextc = c+1;
        if (nextc == 9) { 
            nextr = r+1; // inc row when next col reaches end ie 9
            nextc = 0; // reset next col to 0
        }
        
        //how dig is placed?
        if(sudoku[r][c] != 0) {
            return sudokuSolve(sudoku, nextr, nextc); // call next cell if it is not empty
        } else {
            //place the dig(1 to 9) if it is empty 
            for(int dig = 1; dig<=9; dig++) {
                //is it safe to place the dig 
                if(isSafe(sudoku, r, c, dig)) {
                    sudoku[r][c]=dig; //place the dig
                   
                    if(sudokuSolve(sudoku, nextr, nextc)){
                        return  true; // call for next r and c and return true is solu exists
                    }

                    sudoku[r][c] = 0; // backtrack if solu does not exist
                } 
            }
        }
        return false; // if no solu exists
    }
    
    public static void main(String[] args) {
        int[][] sudoku = {
            {1, 0, 0, 0, 4, 6, 9, 0, 0},
            {0, 5, 0, 0, 0, 0, 3, 1, 0},
            {0, 9, 8, 0, 0, 0, 0, 0, 4},
            {0, 0, 0, 0, 9, 0, 0, 0, 7},
            {0, 0, 0, 2, 5, 0, 0, 0, 9},
            {7, 0, 0, 0, 0, 3, 0, 0, 8},
            {0, 2, 0, 0, 0, 5, 8, 7, 0},
            {0, 3, 0, 0, 0, 1, 0, 6, 0},
            {0, 6, 4, 3, 0, 0, 0, 0, 0}
        }   ;    
        // int[][] sudoku = { 
        // {0, 0, 8, 0, 0, 0, 0, 0, 0},
        // {4, 9, 0, 1, 5, 7, 0, 0, 2},
        // {0, 0, 3, 0, 0, 4, 1, 9, 0},
        // {1, 8, 5, 0, 6, 0, 0, 2, 0},
        // {0, 0, 0, 0, 2, 0, 0, 6, 0},
        // {9, 6, 0, 4, 0, 5, 3, 0, 0}, 
        // {0, 3, 0, 0, 7, 2, 0, 0, 4},
        // {0, 4, 9, 0, 3, 0, 0, 5, 7},
        // {8, 2, 7, 0, 0, 9, 0, 1, 3} };

        System.out.println("Unsolved sukdoku");
        printSudoku(sudoku);

        if(sudokuSolve(sudoku, 0, 0)) {
            printSudoku(sudoku);
        } else {
            System.out.println("No solution");
        }
    }   
}
