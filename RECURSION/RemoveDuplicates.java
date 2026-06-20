public class RemoveDuplicates {
    //Remove duplicates from a string
    //use for loop
    public static void removeDuplicates(String str) {
        StringBuilder sb = new StringBuilder(""); // Result without duplicates      
        boolean [] map = new boolean[26];  // Array to track characters that have been added to sb
        
        for (int i = 0; i < str.length(); i++) {
            char currChar = str.charAt(i);

            // If the character has not been added yet (not marked as true in map)
            if (map[currChar - 'a']==false) {
                sb.append(currChar); // // Add it to the sb
                map[currChar - 'a'] = true; // Mark it as seen in the map
            }
        }
        System.out.println(sb.toString());
    }
    // recursion
    public static String removeDuplicates2(String str, int i, StringBuilder newStr, boolean [] map) {
        if(i == str.length()){ // base
            return newStr.toString();
            
        }

        char currChar = str.charAt(i);
        if (map[currChar-'a'] == true) { // work
            return removeDuplicates2(str, i+1, newStr, map);
        } else {
            map[currChar-'a'] = true;
            return removeDuplicates2(str, i+1, newStr.append(currChar), map);
        }
    }

    public static void main(String[] args) {
        System.out.println("1");
        removeDuplicates("abbccddeaaabbbbcaaaadddeeefghi");

        System.out.println( removeDuplicates2("abbccddeaaabbbbcaaaadddeeefghiaaaaabbbbiiii", 0, new StringBuilder(), new boolean[26]));

       ;   
        
    }
}