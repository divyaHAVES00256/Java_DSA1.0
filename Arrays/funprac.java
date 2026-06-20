
public class funprac{

    //1) Average of three numbers ..
    /*
    public static int avg(int a, int b, int c){
        int avg = (a + b + c)/3;
        return avg;
    }*/

    //2) fint the number is even or not..   
    /*
    public static boolean isEven(int num){
            
        if(num % 2 == 0){
            return true;
        }
        return false;
    }*/

   //3) Palindrome.. 
   
    // reverse of num 
    public static int rev(int num){
        int revnum = 0;
        while (num > 0){
            int lastdig = num % 10;  //get the last digit
            revnum = (revnum * 10 ) + lastdig  ; // modify revnum
            num /= 10; // remove last digit
        }
        return revnum;
    }
    
    // compare revnum and num to chk wether the num is palindraome or not..
    public static boolean check(int pnum){
        if(pnum == rev(pnum)){
            return true;
        }
        return false;
    }
    

   //4) Sum of digits..
   /*
   public static int sumofdig(int num){
        int sum = 0;
        while (num > 0){
            int ld = num % 10;
            sum += ld;
            num /= 10;
        }

        return sum;
   }*/
   
    public static void main(String args[]){
        // System.out.print(sumofdig(111));

        // System.out.print(check(454));

        // System.out.print(isEven(901));
         
        // System.out.print(avg(112, 14, 16));

        double x = 0.00005;
        System.out.println("log1p of x is: " + Math.log10(2));
        System.out.println("log1p of x is: " + Math.log(x+1));
        System.out.println("expm1 of a is: " +Math.exp(0.001)); 
        

    }
}