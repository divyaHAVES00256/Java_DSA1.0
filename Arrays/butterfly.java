public class butterfly{
    //sdhm's
    public static void butterfly_pattern1(int n){
        //upper half

        for (int i = 1; i <= n; i++) {
            //stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            //spacees
            for (int j = 1; j <= 2*(n-i); j++) {
                System.out.print("  ");
            }
            //stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        //lower half

        for (int i = n; i >= 1; i--) {
            //stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            //spacees
            for (int j = 1; j <= 2*(n-i); j++) {
                System.out.print("  ");
            }
            //stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // obtimized1b

    public static void stars_spaces1b(int n, int i){
        //stars
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
        //spacees
        for (int j = 1; j <= 2*(n-i); j++) {
            System.out.print("  ");
        }
        //stars
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
        System.out.println(); 
    }
    public static void butterfly_pattern1b(int n ){
        //upper half

        for (int i = 1; i <= n; i++) {
            stars_spaces1b(n, i);   
        }        
        //lower half

        for (int i =n; i >= 1; i--) {
            stars_spaces1b(n, i);   
        }   
    }


    //optimized1c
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
    

    //mine
    public static void butterfly_pattern2(int n){
        int half = n/2;
        //upper half
        for (int i = 1; i <= half; i++) {
            //stars left 
            for (int j = 1; j <= i; j++) {
                System.out.print(" *");
            }
            //spaces left
            for ( int j = 1; j <= half-i; j++){
                System.out.print("  ");
            }
            //spaces right
            for (int j = 1; j <= half-i; j++ ){
                System.out.print("  ");
            }
            //stars right
            for (int j = 1; j <= i; j++ ){
                System.out.print(" *");
            }
            
            System.out.println();
        }
        //lower half
        for (int i = 1; i <= half; i++) {
            //stars left
            for (int j = 1; j <= half-i+1; j++) {
                System.out.print(" *");
            }
            //spaces left
            for ( int j = 1; j <= i-1; j++){
                System.out.print("  ");
            }
            //spaces right
            for (int j = 1; j <= i-1; j++ ){
                System.out.print("  ");
            }
            //stars right
            for (int j = 1; j <= half+1-i; j++ ){
                System.out.print(" *");
            }    
            System.out.println();
        }  
    } 

    public static void main(String args[]){
        butterfly_pattern1b(4);
    }
    
}