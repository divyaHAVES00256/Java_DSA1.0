//find solution of maze with min steps using recursion (memoization dp bfs for optimization)
// O(4^n*m)
public class RatInMaze {
    static int minSteps = Integer.MAX_VALUE; //min step to reach end
    static int[][] minStepMaze; //min step maze

    //copy initial maze to find minstepmaze
    public static void copyMaze(int[][] maze) {
        for(int i = 0; i < maze.length; i++) {
            for(int j =0; j <maze[0].length; j++) {
                minStepMaze[i][j] = maze[i][j];
            }
        }
    }
   
    //print solved maze
    public static void printSolu(int[][] maze){
        System.out.println("==solved maze==");
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
    }

    //find if the current position is valid or not
    public static boolean isSafe(int[][] maze,int[][] solu, int r, int c) {
        if(r<0 || r == maze.length || c <0 || c == maze[0].length|| maze[r][c] == 0 || solu[r][c]==1 ){
            return false;
        }
        return true;
    }

    // if valid them move to next position
    public static void solveMaze(int[][] maze,int[][] solu, int r, int c, int steps) {
        //base
        if(r == maze.length-1 && c == maze[0].length-1) {
            solu[r][c] = 1;

            //for min step solu
            if(steps < minSteps) {
                minSteps = steps;
                copyMaze(solu);//copy maze with min Step in minStepMaze
            }

            solu[r][c] = 0;//backtrack last step
            return;
        }

        //recurion
        //chk vality of the curr position 
        if(isSafe(maze,solu, r, c)){
            solu[r][c] = 1; //mark visitwed

            solveMaze(maze, solu, r + 1, c, steps+1); // Down
            solveMaze(maze,solu, r, c - 1, steps+1); // Left
            solveMaze(maze, solu, r, c + 1, steps+1); // Right 
            solveMaze(maze,solu, r - 1, c, steps+1); // Up
    
            solu[r][c] = 0; //backtack and mark unvisited
        }
    }

    public static void main(String[] args) {
        // int[][] maze = {
        //     {1, 0, 1, 1, 1, 0, 1, 0, 1, 1},
        //     {1, 1, 1, 0, 1, 0, 1, 1, 1, 0},
        //     {0, 0, 1, 0, 1, 1, 1, 0, 0, 1},
        //     {1, 1, 1, 1, 0, 0, 1, 1, 1, 1},
        //     {0, 1, 0, 1, 1, 1, 0, 1, 0, 1},
        //     {1, 1, 0, 0, 0, 1, 1, 1, 0, 1},
        //     {1, 1, 1, 1, 0, 1, 0, 0, 0, 1},
        //     {1, 1, 1, 0, 0, 1, 1, 1, 1, 1},
        //     {1, 1, 1, 1, 1, 0, 0, 0, 1, 0},
        //     {0, 0, 0, 1, 1, 1, 1, 0, 1, 1}
        // };

        int maze[][] = { 
            { 1, 0, 1, 1, 1 },
            { 1, 1, 1, 0, 1 },
            { 0, 1, 1, 0, 1 },
            { 1, 0, 1, 1, 1 }};

        minStepMaze = new int[maze.length][maze[0].length];// min step maze

        int[][] solu = new int[maze.length][maze[0].length];
        for(int i=0; i<solu.length; i++) { //initialize solu maze with 0
            for(int j=0; j<solu[0].length; j++) {
                solu[i][j] = 0;
            }
        }
        solveMaze(maze, solu, 0, 0, 0); 
        
        System.out.println("Min steps maze : " + minSteps);
        printSolu(minStepMaze);

        
    }
}
