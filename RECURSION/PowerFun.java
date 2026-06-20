public class PowerFun {
    //find x^n tc : o( n)
    public static int power(int x, int n) {
        if (n == 0){
            return 1;
        }
        
        return x * power(x, n-1);  
    } 
    // better tc : o(n)
    public static int power1(int x, int n) {
        if (n == 0){
            return 1;
        }
        int half = power1(x, n/2)*power1(x, n/2);

        if(n%2!=0) {
            return half*x;
        }
        return half;  
    } 
    // optimized tc : o(log n)
    public static int power2(int x, int n) {
        if(n==0 ) {
            return 1;
        } else {
            int r = power2(x, n/2);
            if(n%2 ==0) {
                return r*r;
            } else {
                return x*r*r;
            }
        }
    } 
    public static void main(String[] args) {
        System.out.println(power1(2, 4));
    }
}