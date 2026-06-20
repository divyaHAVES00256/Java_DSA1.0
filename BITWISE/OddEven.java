public class OddEven{
    public static void main(String[] args) {
        int num  = 11001010;
        // long lsb = num%10;
        // if (lsb == 1) {
        //     System.out.println("Odd");
        // } else {
        //     System.out.println("Even");
        // }

        int bitMask = 1;
        if((num & bitMask) == 1) {
            System.out.println("Odd");
        } else {
            System.out.println("Even");
        }
        

    }
}