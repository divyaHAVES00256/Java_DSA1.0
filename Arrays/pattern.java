public class pattern{
    public static void main(String[] args){
        // 1.) Print 4*4 grid of star 
            /* 
                * * * *
                * * * *
                * * * *
                * * * *
            */
        
        /*
        for(int i = 1; i<=4; i++){
            for(int j = 1; j<=4; j++){
                System.out.print(" *");
            }
            System.out.println(); //Moves to next line after print a row
        } 
        */

        // 2.) Reverse right half pyramid 
            /* 
                ****
                ***
                **
                *         
            */
                 
            //  M1.

            /*
        int n = 4, x = 0; // Variables must be defined outside of the loop for proper working
        for(int i = 0; i<4; i++){
            
            for(int j = 1; j <= n-x; j++){
                System.out.print(" *");
            }
            x=x+1; //This will decrease j  loop value eg: j<=4 then, j<=3 nd so on till j<=1..
            System.out.println(); //Moves to next line after print a row
        }        
         */

            // M2
            /*
        int p = 4;
        for(int a = 0; a<4; a++){     
            for(int b = 1; b <= p-a; b++){
                System.out.print(" *");
            }      
            System.out.println(); //Moves to next line after print a row
        }  

        //  3.) Right half pyramid        
        /* 
                *
                **
                ***
                ****      
        */

        /*
        for (int i = 4; i >= 1; i--){
            for (int j = 1; j <= 4 - (i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
                    
         */

        // 4.) Left half pyramid
        /* 
                 *
                **
               ***
              ****      
        */

       /*
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }
            for ( int j = n; j > (n-i); j--){
                System.out.print("*");
            }
            System.out.println();
        }
           
        */

       // 5.) Inverse Left half pyramid
       /*
       ***
        **
         *
       */
            //M1    
       /*
        for (int i = n; i>0; i--){
                for (int j = 0; j < n-i; j++){
                    System.out.print(" ");
                }
                for ( int j = 0; j < i; j++){
                    System.out.print("*");
                }
                System.out.println();
        }
        */
       // 5.) Inverse Left half pyramid
            //M2   
       /*
        for (int i = 0; i<n; i++){
            for (int j = 0; j < i; j++){
                System.out.print(" ");
            }
            for ( int j = n; j > i; j--){
                System.out.print("*");
            }
            System.out.println();
        }
        
        */
    }
}