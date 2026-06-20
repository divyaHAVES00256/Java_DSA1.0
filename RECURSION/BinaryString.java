public class BinaryString {

    // print all the string which doesnot have consecutive 1 
    
    //Stringbuilder
    public static void printBinStringB(int n, int lp, StringBuilder sb) {
        if (n == 0) {
            System.out.println(sb.toString());
            return;
        }
        // System.out.println(" n:" +n + " lp :" + lp+ " st :"+  sb);
        printBinStringB(n-1, 0, new StringBuilder(sb).append("0") );
        if(lp == 0) {
            printBinStringB(n-1, 1, new StringBuilder(sb).append("1"));
        }
    }
    
    // String
    public static void printBinString(int n, int lp, String st) {
        if (n == 0) {
            System.out.println(st);
            return;
        }
        // System.out.println(" n:" +n + " lp :" + lp+ " st :"+  st);
        printBinString(n-1, 0, st+"0" );
        if(lp == 0) {
            printBinString(n-1, 1, st+"1" );
        }
    }

    public static void main(String[] args) { 

        printBinStringB(3, 0, new StringBuilder(""));
        System.out.println("ashjhgjg");
        printBinString(3, 0, "");
    }

        
    
}