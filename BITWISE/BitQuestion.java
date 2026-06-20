public class BitQuestion{
    public static int Count(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    } 

    // get ith bit
    public static void getIthBit(int n, int i) {
        int bitMask = 1 << i;
        int result = n & bitMask;
        if (bitMask <= n) {
            if (result == 0) {
                System.out.println("The " + i + "th bit is 1");
            } else {
                System.out.println("The " + i + "th bit is 1");
            }
        } else {
            System.out.println("There is no " + i + "th bit");
        }
    }

    // set ith bit
    public static int setIthBit(int n, int i) {
        int bitMask = 1 << i;
        int res = n | bitMask;
        return res;
    }

    // clear ith bit
    public static int clearIthBit(int n, int i) {
        int bitMask = ~(1 << i);
        int res = n & bitMask;
        return res;
    }

    // update ith bit
    public static int updateIthBit(int n, int i, int val) {
        // m1
        // if (val == 0) {
        //     return clearIthBit(n, i);
        // } else {
        //     return setIthBit(n, i);
        // }

        // m2
        n = clearIthBit(n, i);
        int bitMask = val << i;
        return n | bitMask;
    }

    // clear last i bits
    public static int clearLastIBits(int n, int i) {
        // m1
        // for(int bit = 0; bit < i; bit++) {
        //     n = clearIthBit(n, bit);        
        // }    
        // return n;

        // m2
        // for (int bit = 0; bit < i; bit++) {
        //     int bitMask = ~(1<<bit);
        //     n = n & bitMask;
        //     bitMask = 1;
        // }
        // return n;

        // m3
        int bitMask = (~0) << i;
        return n & bitMask;
    }

    // clear range of bits
    public static int clearRangeIJBits(int n, int i, int j) {
        // m1
        // for(int bit = i; bit <= j; bit++) {
        //     n = clearIthBit(n, bit);        
        // }    
        // return n;   

        // m2
        int a = (~0) << (j+1);
        int b = (1 << i) - 1;
        int bitMask = a|b;
        return n & bitMask;
    }

    //  check wether power of two or not
    public static boolean perfectSquare(int n) {
        if ((n & (n-1)) == 0) {
            return true;
        } 
        return false;
    }

    // count number of 1 or set bits
    public static int countSetBit(int n) {
        int count = 0;
        int bitMask = 1;
        while (n > 0) {
            if ((n & bitMask) == 1) {
                count++;
            }
            n = n >>1;
        }
        return count;
    }

    // Fast exponentiation
    public static int fastExp(int a, int n) {
        // m1
        // if (n == 0) {
        //     return 1;
        // } else if (n == 1) {
        //     return a;
        // } else {
        //     int r = (int)Math.pow(a, n/2);
        //     if (n%2 == 0) {
        //         return r*r;
        //     } else {
        //         return a*r*r;
        //     }
        // }

        // m2 a^n
        int ans = 1;
        while (n>0) {
            if ((n&1) == 1) {
                ans *= a;
            } 
            a *= a;
            n = n >> 1;
        }
        return ans;
    }

    // modular exponentiation
    public static float modularExp(int a, int n, int x) {
        return (fastExp(a, n) % x);
    }

    public static void main(String[] args) {
        System.out.println(modularExp(8, 3, 5));
    }
}