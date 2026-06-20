public class Factorial {
    public static int calFact(int n) {
        if(n>=0) {
            if (n == 0) {
                return 1;
            }
            n = n * calFact(n-1);
            return n; 
        } else {
            return -1;
        }   
    }
    public static void main(String[] args) {
        System.out.println(calFact(-1));
    }
}