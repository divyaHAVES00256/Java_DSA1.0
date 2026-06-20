import java.util.*;
//count substring which have same initial and final

public class SubstringCounter {
    //bruteforce
    public static void countSubstring(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                String sub = str.substring(i, j);
                if (sub.charAt(0) == sub.charAt(sub.length() - 1)) {
                    System.out.println(sub);
                }
            }
        }
    }

    //recursion
    public static int countSubstring2(String str, int i, int j) {
        if (i == str.length()) {
            return 0;
        }
        if (j == str.length()) {
            return countSubstring2(str, i + 1, i + 1);
        }
        int count = 0;
        String substr = str.substring(i, j + 1);
        if (substr.charAt(0) == substr.charAt(substr.length() - 1)) {
            System.out.println(substr);
            count = 1;
        }
        return count + countSubstring2(str, i, j + 1);
    }
    //maam
    public static int countSubstrs3(String str, int i, int j, int n, Set<String> substrings) {
        if (n == 1) {
            substrings.add(String.valueOf(str.charAt(i))); // Add the single character substring
            return 1;
        }
        if (n <= 0) {
            return 0;
        }

        // Count substrings excluding the character at index i
        int count1 = countSubstrs3(str, i + 1, j, n - 1, substrings);
        // Count substrings excluding the character at index j
        int count2 = countSubstrs3(str, i, j - 1, n - 1, substrings);
        // Count substrings excluding both characters at i and j
        int count3 = countSubstrs3(str, i + 1, j - 1, n - 2, substrings);

        // Total count of substrings
        int res = count1 + count2 - count3;

        // If characters at i and j are the same, add the substring formed by them
        if (str.charAt(i) == str.charAt(j)) {
            String substring = str.substring(i, j + 1);
            substrings.add(substring); // Add the substring from i to j
            res++; // Increment the count for this substring
        }
        return res;
    }

    public static void main(String[] args) {
        String str = "rara";
        Set<String> substrings = new HashSet<>();

        
        
        int count = countSubstrs3(str, 0, str.length() - 1, str.length(), substrings);
        
        // System.out.println("Count of distinct substrings: " + count);
        // System.out.println("Distinct substrings: " + substrings);
    }

}