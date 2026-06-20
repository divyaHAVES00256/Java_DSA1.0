public class TimeCom {
    public static void main(String[] args) {
        int n = 1000, k = 10;
        for (int i = 0; i < n; i+=k) {
            for (int j = i+1; j <= k; j++) {
                System.out.println("i = " + i + ", j = " + j);
            }
            // System.out.println();
        }
    }
}
