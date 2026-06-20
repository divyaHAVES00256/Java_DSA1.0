public class function {
    //cal by valye in java: changes are only in unction not the main fun
    public static int changea( int a) {
        a=10;
        return a;
    }
    public static void changeb( int b) {
        b=10;
        System.out.println(b);
    }

    public static void swap( int a, int b) {
        int tem = a;
        a=b;
        b=tem;
        System.out.println( a+" : a ");//15
        System.out.println( b+" : b ");//5
       
    }
    public static void main(String[] args) {
        int a=5;
        System.out.println(changea(a));//10
        System.out.println(a);//5

        int b = 15;
        changeb(b);//10
        System.out.println(b);//15

        swap(a, b);
        System.out.println(a+" : a");//5
        System.out.println(b+" : b");//15
    }
}
