public class RemoveDuplicates {
    public static void removeDuplicates(String str) {
        StringBuilder sb = new StringBuilder("");
        sb.append(str.charAt(0));
        
        for (int i = 1; i < str.length(); i++) {
            boolean isDup = false;
            for(int j = 0; j < sb.length(); j++) {
                if (str.charAt(i) == sb.charAt(j)) {
                    isDup = true;
                    break;
                } 
            }
            if (!isDup) {
            sb.append(str.charAt(i));
            }
        }
        System.out.println(sb.toString());
    }

    public static void removeDuplicates2(String str) {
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

  
    

    public static void main(String[] args) {
        // System.out.println(removeDuplicates("aabbccddeeffghi"));
        removeDuplicates2("abbccddeaaabbbbcaaaadddeeefghi");
        
    }
}