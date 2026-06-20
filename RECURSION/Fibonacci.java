public class Fibonacci {
    //fibonacci series ..where 0 is 1st term
    public static void calFib(int n) {
        int [] fib = new int[n];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i < n; i++) {
            fib[i] = fib[i-1]+fib[i-2];
        }

        for(int i = 0; i < fib.length; i++) {
            System.out.print(fib[i] + " ");
        }
    }

    //fibonacci series ..where 0 is 1st term
    public static void calFib1(int n) {
        int prev = 0, curr = 1;

        System.out.print(prev + " " + curr + " ");  

        for (int i = 2; i < n; i++) {
            int next = prev + curr;
            System.out.print(next + " ");
            prev = curr;  
            curr = next; 
        }
    }

    //find term in fibonacci recursively .. let 0 is 0th term
    public static int calFib2(int n) {
        if(n == 0 || n == 1){
            return n;
        }
        int f1 = calFib2(n-1) ;
        int f2 = calFib2(n-2);
        // n = calFib2(n-1) + calFib2(n-2);
        return f1 + f2;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.print(calFib2(n));
       
        //series upto n terms stating from 0
        // for(int i = 0; i <= 10; i ++) {
        //     System.out.print(" "+calFib2(i));
        // }
        
        
        
    }
}