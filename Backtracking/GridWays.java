public class GridWays{
    //direct maths permutation linear
    public static int fact(int n) {
        if(n==0){
            return 1;
        }
        return n*fact(n-1);
    }
    public static int gridWays0(int r, int c){
        int tP = fact(r-1 + c-1); //total path r-1 + c-1
        int cD = fact(r-1); //common down
        int cR = fact(c-1); //common right

        return tP/(cD*cR);
    }

    //recursiion exponantial
    public static int gridWays(int i, int j, int r, int c){
        //base 
        if(i==r-1 || j==c-1){
            return 1;
        } else if ( i==r || j==c) {
            return 0;
        }
        
        int right = gridWays(i, j+1, r, c);

        int down = gridWays(i+1, j, r, c);
        
        return right + down;
    }

    public static void main(String[] args) {
        int n = 4, m= 3;
        
        System.out.println(gridWays0(n, m));
        System.out.println(gridWays(0, 0, n, m));
       
    }

}