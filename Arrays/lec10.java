public class lec10{
    public static void main(String[] args){
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter number : ");
        // int numb = sc.nextInt();

        // keep entering untill user enters a multiple of 10 


        // 1.)use while loop
            
            // while (true) {
            //     if (numb == 0) {
            //         System.out.println("Numberis 0");
            //         System.out.print("Please enter another number : ");
            //         numb = sc.nextInt();
            //     } else if (numb % 10 == 0) {
            //         System.out.println("Number is divisible by 10");
            //         break;
            //     }else{
            //         System.out.println("Number is not divisible by 10");
            //         System.out.print("Please enter another number : ");
            //         numb = sc.nextInt();

            //     }
            // }
            
        //2.) use do-while
        
            // do{
            //     System.out.print("Please enter number : ");
            //     int numb = sc.nextInt();

            //     if (numb % 10 == 0) {

            //         System.out.print("Number divisibel by 10 ");
            //         break;
            //     }
            // } while (true);
        

        //keep entering except multiple of 10


        //1.) 
        
        
            // while (true) {
            //     System.out.print("Enter numb : ");
            //     int numb = sc.nextInt() ;
                
            //     if (numb % 10 == 0) {
            //         continue;
            //     } else {
            //         System.out.println("printed numb : " + numb);
            //     }
               
                
            // }
            
        // whether number is prime or not

        // if (n == 2) {
        //     System.out.print("number is 2");
        // } else if (n == 1) {
        //     System.out.print("not prime or composite");
        // } else {
        //     boolean isPrime = true;
            
        //     for (int i = 2; i <= Math.sqrt(n); i++) {
        //         if (n % i == 0) {
        //             isPrime = false;
        //             // break; 
        //         }
        //     }
            
            
        //     if (isPrime == true && n > 1) { 
        //         System.out.println("is prime");
        //     } else {
        //         System.out.println("not prime");
        //     }
        // } 
        

     // Practice question

    //  1.) keep entering nuber and calculate the even and odd sum separately

            // int odd = 0;
            // int even = 0;
            // while (true) {
            //     if (n % 2 == 0){
            //         even = even + n;
            //         System.out.println("Even sum : " + (even));
                    
            //     } else {
            //         odd = odd + n;
            //         System.out.println("Odd sum : " + (odd));
            //     }
            //     n = sc.nextInt();
            // }        

    // Fcatorial if a number
            // int fact = 1;
            // for (int i = n; i >= 1; i--){
            //     fact = n * (n - 1);
            // }

            // System.out.print("the factorail of " + n + " is " + fact );

    }
}