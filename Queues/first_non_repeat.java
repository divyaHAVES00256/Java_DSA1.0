

public class first_non_repeat {

    public static int  nonRepeat(String str){
       int ans = -1;
        for(int i =0; i<str.length(); i++){
            boolean repeat = false;
            char c = str.charAt(i);

            for(int j=0; j<str.length(); j++){
                char d = str.charAt(j);
                if(i != j && c==d){
                    repeat = true;
                    break;
                }
            }
            if(!repeat){
                return i;
            }
        }

        return -1; // if no non-repeating character found
    }



    public static int removeDuplicates(String str) {     
        int [] freq = new int[26]; 
        
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i) - 'a']++;
        }

        for (int i = 0; i < str.length(); i++) {
            if(freq[str.charAt(i)-'a'] ==1){
                return i;
            }
        }

        return -1;
        
    }


    //using queue

    public static void main(String[] args) {
        String str = "leetcode";
        System.out.println(nonRepeat(str));

        System.out.println(removeDuplicates(str));
    }
}
