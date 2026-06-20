

public class StringCompress {
    public static void main(String[] args) {
        // this code does do string compressing but find unique characters in a string
        // String str = "aabeebccddef";
        // System.out.println(str);

        // StringBuilder sb = new StringBuilder("");
        // sb.append(str.charAt(0));
        
        // for (int i = 1; i < str.length(); i++) {
        //     boolean found = false;
        //     for(int j = 0; j < sb.length(); j++) {
        //         if(str.charAt(i) == sb.charAt(j)) { 
        //             found = true;
        //             break;    
        //         } 
        //     }
        //     if (found == false) {
        //         sb.append(str.charAt(i));
        //     }
        // }
        // System.out.println(sb.toString());


        // m2 string compressor .. O(n)

        String str = "aabeebccddeff";
        StringBuilder sbtr = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            int count = 1;
            while (i<str.length()-1  && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }
            sbtr.append(str.charAt(i));
            if (count > 1) {
                sbtr.append(count);
            }    
        }
        System.out.println(sbtr.toString());

        // m3 string compressor.. O(n)

        // String str = "aabeebccddef";
        // String newstr="";
        // for (int i = 0; i < str.length(); i++) {
        //     Integer count = 1;
        //     while (i<str.length()-1  && str.charAt(i) == str.charAt(i+1)){
        //         count ++;
        //         i++;
        //     }
        //     newstr += str.charAt(i);
        //     if (count > 1) {
        //         newstr += count.toString();
        //     }
        // }
        // System.out.println(newstr);

        // m4 
        // String input = "AAABCBBBC";
        // int count = 1;
        // char last = input.charAt(0);
        // StringBuilder output = new StringBuilder();
        // for(int i = 1; i < input.length(); i++){
        //     if(input.charAt(i) == last){
        //     count++;
        //     }else{
        //         if(count > 1){
        //             output.append(""+count+last);
        //         }else{
        //             output.append(last);
        //         }
        //     count = 1;
        //     last = input.charAt(i);
        //     }
        // }
        // if(count > 1){
        //     output.append(""+count+last);
        // }else{
        //     output.append(last);
        // }
        // System.out.println(output.toString());
    }

        
    
}