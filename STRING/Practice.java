public class Practice {
    
    public static void main(String[] args) {
        //1)lower case vowels counting
        // String str = "aeiou";
        // int count = 0;
        // for (int i = 0; i < str.length(); i++) {       
        //     char c = str.charAt(i);
        //     char lower = Character.toLowerCase(str.charAt(i));
        //     if ((lower == c) && (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u')) {
        //         count++;
        //    }
        // }
        // System.out.println(count);

    // 2) find o/p
        // String str = "test";
        // String str2 = "te" + "st";
        // if (str == str2){
        //     System.out.println("true");
        // } else {
        //     System.out.println("false");
        // }

        // String str3="ApnaCollege".replace('l',' ');
        // System.out.println(str3);
    
    // 4) Determine if 2 Strings are anagrams of each other ... 
        // m1 tc: O(n*n) sc: O(1)

        // String str1 = "ra ce";
        // String str2 = "care";     
        // boolean found = false;
        // if (str1.length() == str2.length()) {
        //     for(int i = 0; i < str1.length(); i++) {
        //         for (int j = 0; j < str2.length(); j++) {
        //             if (str1.charAt(i) == str2.charAt(j)) {
        //                 found = true;
        //             }     
        //         }
        //     }         
        // }
        // if(found == false) {
        //     System.out.println("Not an anagram");
        // } else {
        //     System.out.println("An anagram");
        // }    

        // m2 TC:O(n)  SC:O(n) 
        // String str1 = "a!b@c#";
        // String str2 = "#c@b!a";  
        // if (str1.length()==str2.length()) {
        //     // convert both strings to char arrays
        //     char[] charArr1 = str1.toCharArray();
        //     char[] charArr2 = str2.toCharArray();
        //     // sort array
        //     Arrays.sort(charArr1);
        //     Arrays.sort(charArr2);
        //     if (Arrays.equals(charArr1, charArr2)){
        //         System.out.println("An anagram");
        //     } else {
        //         System.out.println("Not an anagram");
        //     }
        // } else {
        //     System.out.println("Not an anagram");
        // }

        String s1 = "Javatpoint";  
        String s2 = s1.intern();  

        String s3 = new String("Javatpoint");  
        String s4 = s3.intern();          
        System.out.println(s1==s2); // True  
        System.out.println(s1==s3); // False  
        System.out.println(s1==s4); // True       
        System.out.println(s2==s3); // False  
        System.out.println(s2==s4); // True        
        System.out.println(s3==s4); // False

       
        
    }
}