public class Practise {
    public static void SwapNum(int x, int y) {
        //swap using xor
        x=x^y;
        y=x^y;
        x=x^y;
        System.out.println("After swap: x = "+x+" and y = "+y);
    }
    public static void main(String[] args) {
        int x=6,y=7;
        System.out.println("Before swap: x = "+x+" and y = "+y);
        SwapNum(x, y);

        System.out.println(~21);

        int n = 6;
        System.out.println(n+" + "+1+" is "+-~n);
        x = -4;
        System.out.println(x+" + "+1+" is "+-~x);
        x=0;
        System.out.println(x+" + "+1+" is "+-~x);

        for(char ch='A';ch<='Z';ch++) {
            System.out.println((char)(ch|' '));
        }
    
        
    }
}