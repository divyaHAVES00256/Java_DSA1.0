
public class patternfunction{

    //1)my logic2.0 for hollow rectangle
    /*
    public static void hollowrec(int rows, int cols){
        for (int i = 1; i <= rows; i++) { 
            if (i == 1 || i == rows) {
                for (int j = 1; j <= cols; j++) {
                    System.out.print("* " );
                }

                
            } else {
                for (int k = 1; k <= cols; k++) {
                    if (k == 1 || k == cols){
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }   
                }
               
            }

            System.out.println();
        }
    }

    // maaam's approach for hollow rectangle
    public static void hollowrec_mam(int rows, int cols){
        for (int i = 1; i <= rows; i++) { 

            for (int j = 1; j <= cols; j++ ) {
                if (i == 1 || i == rows || j == cols || j == 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
           
            System.out.println();
        }
    }
    */

   //2)right half pyramid
   /*
     *
    **
   *** 
   */
   /*
   public static void right_half_pyramid(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
   }*/

  //3)reverse left half pyramid
  /*
  ***
  **
  *
  */
  /*
    public static void reverse_left_half_pyramid(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= n-i; j++){
                System.out.print(j);
            }
            for (int j = 1; j <= i; j++){
                System.out.print(" ");
            }
            
            System.out.println();
        }
    }
    */

   //4a)Floyed's Triangle..
   /*
   1
   23
   456
   */
   /*
    public static void Floyed_tri(int n){
        int count = 1;
        for (int i = 1; i <= n; i++) {
            
            for (int j = 1; j <= i; j++){
                System.out.print(count + " ");
                count++;
            }
            for (int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            
                
            System.out.println();
        }
    }
    */
    //4b)1-0 Triangle..
    /*
    1
    01
    101
    */
    /*
    public static void one_zero_tri(int n){
        for (int i = 1; i <= n; i++) { 
            for (int j = 1; j <= i; j++){
                if ((i+j) % 2 == 0){
                    System.out.print(1 +" ");
                } else {
                    System.out.print(0 + " ");

                } 
            }
            for (int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }    
            System.out.println();
        }
    }*/
   
 //5)butterfly print in butterfly file..
 //6) Solid rhombus
 /*
    public static void solid_rhombus(int n){
        for (int i = 1; i <= n; i++) {
            // spaces
            for (int j = 1; j <= n-i; j++){
                System.out.print("  ");
            }

            //stars
            for (int j = 1; j <= n; j++){
                System.out.print("* ");
            }
        System.out.println()
        }
    }
    */

   //7)Diamond
   /*
    public static void spaces_stars(int n, int i) {
        //spacse
            for (int j = 1; j <= n-i; j++) {
                System.out.print("- ");
            }

            //stars 
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("* ");
            }
                
            System.out.println();
    }
        
    public static void diamond(int n){
        //upper half
        for (int i = 1; i <= n; i++){
                spaces_stars(n,i);
        }

        //lower half
        for (int i = n; i >= 1; i--){
                spaces_stars(n, i);
        }
    }
   */

    

    public static void main(String args[]){
        // one_zero_tri(5);
        // reverse_right_half_pyramid(5);
        // hollowrec_mam(4,5);
        // right_half_pyramid(5);
    }
}