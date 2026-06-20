public class FloorSQRT {
    static int floorSq(int n) {
        if (n==0 || n==1){
            return n;
        }

        int res = 1, sq = 1;
        while(res <= n) {
            sq++;
            res = sq*sq;
        }

        return sq-1;
    }

    public static void main(String[] args) {
        System.out.println(floorSq(10)); // 3

        int a = 10;
        ++a;
        int r = 10;
        r++;

        int b = 10;
        int c = ++b;

        int p = 10;
        int q = p++;
        System.out.print(a + " "+ r+  " " + b + " " + c + " " + p + " " + q);

    }
}
