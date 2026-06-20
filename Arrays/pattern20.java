
public class pattern20 {
    public static void main(String args[]) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();

        // 6.) Hollow rectangle..
        //my logic1.0
        /*
        for (int i = 1; i <= n; i++) { 
            if (i == 1 || i == n) {
                for (int j = 1; j <= n+1; j++) {
                    System.out.print("* " );
                }

                
            } else {
                for (int k = 1; k <= n+1; k++) {
                    if (k == 1 || k == n+1){
                        System.out.print("* ");
                    } else {
                        System.out.print("- ");
                    }   
                }
               
            }

            System.out.println();
        } */

        
    //7) Left pyramid 
    /*
                *
                * *
                * 
    */
    /*
    
        int n = 3;
        int half = n / 2;
            
            // Upper half of the pyramid
        for (int i = 1; i <= half; i++) {
                // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
                // Print spaces
            for (int j = 1; j <= half + 1 - i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
            
            // Lower half of the pyramid
        for (int i = 1; i <= half + 1; i++) {
                // Print stars
            for (int j = 1; j <= half + 2 - i; j++) {
                System.out.print("* ");
            }
                // Print spaces
            for (int j = 1; j <= i - 1; j++) {
                System.out.print(" ") ;
            }
            System.out.println();
        }
    */  
    //8) left half butterfly 
   /*
        *
        **
        **
        *
   */
  /*
        int n = 4;
        int half = n/2;
        //upper half
        for (int i = 1; i <= half; i++) {
            //stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            //spaces
            for ( int j = 1; j <= half-i; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
        //lower half
        for (int i = 1; i <= half; i++) {
            //stars
            for (int j = 1; j <= half-i+1; j++) {
                System.out.print("* ");
            }
            //spaces
            for ( int j = 1; j <= i-1; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    
    */
    //9)inverted left half butterfly 
   /*
        *
       **
       **
        *
   */
  /*
        int n = 6;
        int half = n/2;
        //upper half
        for (int i = 1; i <= half; i++){
            //spaces
            for (int j = 1; j <= half-i; j++ ){
                System.out.print("  ");
            }
            //stars
            for (int j = 1; j <= i; j++ ){
                System.out.print(" *");
            }
            System.out.println();
        }
        //lower half
        for (int i = 1; i <= half; i++){
            //spaces
            for (int j = 1; j <= i-1; j++ ){
                System.out.print("  ");
            }
            //stars
            for (int j = 1; j <= half+1-i; j++ ){
                System.out.print(" *");
            }
             System.out.println();
        }
    */

    }
}
