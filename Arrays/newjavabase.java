public class newjavabase{
    public static void stars1c(int n, int i){
        //stars
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
    }
    public static void stars_spaces1c(int n, int i){
        //stars function call
        stars1c(n, i);

        //spacees
        for (int j = 1; j <= 2*(n-i); j++) {
            System.out.print("  ");
        }

        //stars function call
        stars1c(n, i);
        
        System.out.println();
        
    }
    public static void butterfly1c(int n ){
        //upper half
        for (int i = 1; i <= n; i++) {
            stars_spaces1c(n, i);   
        }       

        //lower half
        for (int i =n; i >= 1; i--) {
            stars_spaces1c(n, i);   
        }   
    }
    
    public static void main(String args[]) {
        butterfly1c(4);
    }
}
