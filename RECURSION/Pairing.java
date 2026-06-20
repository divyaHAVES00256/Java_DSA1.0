public class Pairing {
    // freinds pair problem
    //use reursion
    public static int friendsPair(int n) {
        if(n==1 || n==2) {
            return n;
        }
        //single
        int single = friendsPair(n-1);

        //pairs
        int pair = (n-1) * friendsPair(n-2);

        return single + pair;
    }

    //use fibonacci concept
    public static int friendsPairCount(int n) {
        int a = 1, b = 2, c = 0;
        if (n <= 2) {
            return n;
        }
        for (int i = 3; i <= n; i++) {
            c = b + (i - 1) * a;
            a = b;
            b = c;
        }
        return c;
    }

    

    public static void main(String[] args) {
        System.out.println(friendsPair(1));
        System.out.println(friendsPair(2));
        System.out.println(friendsPair(3));
        System.out.println(friendsPair(43));
        System.out.println(friendsPair(5));


        System.out.println(friendsPairCount(1));
        System.out.println(friendsPairCount(2));
        System.out.println(friendsPairCount(3));
        System.out.println(friendsPairCount(43));
        System.out.println(friendsPairCount(5));


    }
}