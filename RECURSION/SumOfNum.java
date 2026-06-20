public class SumOfNum {
    //print sum of n natural numbers
    public static int sum(int n) {
        if (n == 0){
            return 0;
        }
        n = n + sum(n-1);
        return n;
    } 
    public static void main(String[] args) {
        System.out.println(sum(10));
    }
}