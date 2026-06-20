public class TilingProb{
    public static int tilingProblem(int n) {
        if (n==0 || n==1) {
            return 1;
        } 
        int ver = tilingProblem(n-1);
        
        int hor = tilingProblem(n-2);
        
        // int tot = ver + hor;
        // System.out.println("tot " + tot+" ver " + ver + " hor " + hor);

        return ver + hor;

    }
    public static void main(String[] args) {
        System.out.println(tilingProblem(5));
    }
}