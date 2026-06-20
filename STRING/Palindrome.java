public class Palindrome {
    // both fails when ex: madam and Madam
    // m1) is palindrom /
    public static void reverseString(String str) {
        String revStr = "";
        int n = str.length() - 1;

        for (int i = n; i >= 0; i--) {
            revStr += str.charAt(i);
        }

        // check palindrome 
        if (str.equals(revStr)) {
            System.out.println("is palindrome");
        } else {
            System.out.println("not palindrome");
        }
    }

    // m2)
    public static boolean  isPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i <= n / 2; i++) {
            if (str.charAt(i) != str.charAt(n-1-i)) {
                return false;
            }
        }
        return true;
    }
    

    public static void main(String[] args) {
        String Str = "Madam";
        reverseString(Str);

        System.out.println(isPalindrome(Str));

    
    }
}