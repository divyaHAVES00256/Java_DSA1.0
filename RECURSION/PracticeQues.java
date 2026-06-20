public class PracticeQues {
    //1 Recursively find all the (indices) of a given element and print them
    public static void findIndices(int[] arr, int key, int i) {
        if (i == arr.length) {
            return;
        }

        if (arr[i] == key) {
            System.out.println(i);
        }
        findIndices(arr, key, i + 1);
    }

    //2 Convert num into a String of english words
    public static void numToString(int num) {
        String[] digit = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
        if (num == 0) {
            return;
        }
        int lastDigit = num % 10;
        numToString(num / 10);
        System.out.print(digit[lastDigit] + " ");
    }

    //3 Find Length of a String
    public static int lenOfString(String str) {
        if (str.isEmpty()) {
            return 0;
        }
        return 1 + lenOfString(str.substring(1));
    }

    //4 Print all substrings whose start and end is same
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

    //5 Tower of Hanoi
    public static void hanoi(int n, int start, int end, int[] movCount) {
        if(n==0) {
            return;
        }
        if (n == 1) {
            System.out.println(n + " :" + start + "=>" + end);
            movCount[0]++;
            return;
        } else{
            int aux = 6 - (start + end);
            hanoi(n-1, start, aux, movCount);

            System.out.println(n+ " :" + start+ "=>" + end);
            movCount[0]++;

            hanoi(n-1, aux, end, movCount);

        }
    }

    //5b maam
    private static int movCount2 = 0;
    public static void towerOfHanoi2(int n,String src,String helper,String dest) {
        
        if(n==1) {
            System.out.println("transfer disk "+n+"from "+src+" to "+dest);
            movCount2++;
            return;
        }
        //transfer top n-1 from src to helper using dest as 'helper'
        towerOfHanoi2(n-1,src,dest,helper);

        //transfer nth from src to dest
        System.out.println("transfer disk "+n+"from "+src+" to "+dest) ;
        movCount2++;

        //transfer n-1 from helper to dest using srcas 'helper'
        towerOfHanoi2(n-1,helper,src,dest) ;

    }
    
    public static void main(String[] args) {
        // int[] arr = {2, 3, 2, 4, 5, 6, 2, 7, 2, 2, 2};
        // findIndices(arr, 2, 0);

        // numToString(1230); //o/p : 664, As in java if num statrs with 0 it is considered as octal 
        // System.out.println(lenOfString("string"));

        // countSubstring("strst");
        // System.out.println("sdfghjkl");
        // System.out.println(countSubstring2("abcab", 0, 0));

        // String str = "aaa";
        // System.out.println(countSubstrs3(str, 0, str.length()-1, str.length()));

        int[] movCount = {0};
        hanoi(3, 1, 3, movCount);
        System.out.println("total moves involved : " + movCount[0]);
        
        
        towerOfHanoi2(3, "1", "2", "3");
        System.out.println("total moves : " + movCount2);
        
    }
}