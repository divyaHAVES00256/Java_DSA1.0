public class javabasics{
    //blackbox
    public static void butterfly(int n) {
        int half = n / 2;
        for (int i = 1; i <= n; i++) {
            int stars = i <= half ? i : n - i + 1;
            int spaces = half - stars + 1;
            printStarsAndSpaces(stars, spaces);
        }
    }

    private static void printStarsAndSpaces(int stars, int spaces) {
        for (int i = 1; i <= stars; i++) {
            System.out.print("*");
        }
        for (int i = 1; i <= spaces; i++) {
            System.out.print(" ");
        }
        for (int i = 1; i <= spaces; i++) {
            System.out.print(" ");
        }
        for (int i = 1; i <= stars; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        butterfly(8);
    }


}

    

