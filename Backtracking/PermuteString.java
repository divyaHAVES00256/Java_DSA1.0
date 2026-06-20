public class PermuteString {
    //we are assing we have disdinct elements in the string
    //1) lexicographicaly print : maam
    public static void calPer(String str, String ans) {
        //base
        if (str.length()==0) {
            System.out.println(ans);
            return;
        }
        //this for loop is helping in backtracking
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            String newstr = str.substring(0, i) + str.substring(i+1);
            // System.out.println(" i " + i +" curr " + curr +" str " + str+ " newstr " + newstr);
            calPer(newstr, ans + curr);
        }
    }

    //2) not lexicographical : lovebbr
    public static void calPer2(StringBuilder str, int idx) {
        //base
        if (idx==str.length()) {
            System.out.println(str.toString());
            return;
        }
        for (int i = idx; i < str.length(); i++) {
            // System.out.println(" i " + i +" idx " + idx + " ele " + str.charAt(idx) + " str " + str);
            //swap
            swaps(str, idx, i);

            calPer2(str, idx+1);
            
            //unswap
            // System.out.println("str before unswap " + str);
            swaps(str, idx, i);
        }
    }
    static StringBuilder swaps(StringBuilder sb, int x, int y) {
        char temp = sb.charAt(x);
        sb.setCharAt(x, sb.charAt(y));
        sb.setCharAt(y, temp);
        return sb;
    }

    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("abc");
        calPer2(str, 0);
        
    }
}
