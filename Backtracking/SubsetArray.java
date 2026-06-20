public class SubsetArray {
    public static void subsetArr(String str, int i , int j) {
        if(i == str.length()) {
            System.out.println("null ");
            return;
        }
        if(j == str.length()) {
            subsetArr(str, i+1, i+1);
            return;
        }
        
        System.out.println(str.substring(i, j+1));

        subsetArr(str, i, j+1);
    }

    //backtrack
    public static void subsetArr2(String str, String ans, int i) {
        if(i == str.length()) {
            if(ans.length() == 0) {
                System.out.print(" null");
            } else {
                System.out.print(" " +ans);
            } 
            return;
        }
        //yes choice
        // System.out.println("yes " + i);
        subsetArr2(str, ans + str.charAt(i), i+1);
        
        //no choice
        // System.out.println("no " + i);
        subsetArr2(str, ans, i+1) ;  
    }
    //count
    public static int countsubsetArr3(String str, String ans, int i) {
        if(i == str.length()) {
            // if(ans.length() == 0) {
            //     System.out.print(" null");
            // } else {
            //     System.out.print(" " +ans);
            // } 
            return 1;
        }
        return countsubsetArr3(str, ans, i+1) + countsubsetArr3(str, ans + str.charAt(i), i+1);
    }

    public static void main(String[] args) {
        // subsetArr("str", 0, 0);
        subsetArr2("abc", "", 0);
        // System.out.println(subsetArr3("abc", "", 0));
        
    }
}
