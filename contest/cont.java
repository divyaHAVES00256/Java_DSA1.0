
import java.io.InputStream;

public class cont{
    public static int powerSum(int N){
        int sn = 0;
        while (N != 0) {
            int rem = N%10;
            sn += rem;
            N/=10;
        }
        return sn;  
    }

    public static void main(String[] args) {
        
        System.out.println("Enter number");
        
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int Sn = powerSum(N);

        if(N%Sn == 0) {
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
        

        // powerSum(N);

        // int N = 12;

        // int Sn = 0;
        // while (N != 0) {
        //     int rem = N%10;
        //     n += rem;
        //     N/=10;
        // }

        // if(N%Sn == 0) {
        //     System.out.print("Yes");
        // } else {
        //     System.out.print("No");
        // }

        
        
    }

    private static class Scanner {

        public Scanner(InputStream in) {
        }

        private int nextInt() {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}