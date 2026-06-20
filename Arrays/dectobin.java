public class dectobin{
    public static int dtb(int dec ){
        
        int pow = 0;
        int bin = 0; 
        while (dec > 0) {
            int  rem = dec % 2; // get remainder
            bin += rem * (int)Math.pow(10,pow); //modify binary 
            pow++;
            dec /= 2;
        }

        return bin;   
    }

    // public static int revnum(int num){

        //this method does not work for trailing and leading zero

    //     int rev = 0;  
    //     while (num > 0) {
    //         int rem = num % 10; // Get the last digit
    //         rev= rev * 10 + rem ; // Reverse the number
    //         num /= 10; // Remove the last digit
    //     }

    //     return rev;

    // }

    // public static int dtb(int dec){

    //     int rbin = 0;
    //     while(dec>=1){
    //         int rem = dec % 2; //get remainder of dec
    //         rbin = rbin * 10 + rem; //make rev bin
    //         dec /= 2; //get devisor of dec
    //     }
    //     return revnum(rbin); //use helper function revnum to reverse the rbin
    // }

    public static void main(String args[]){

       
        System.out.print(dtb(2));

    }
}