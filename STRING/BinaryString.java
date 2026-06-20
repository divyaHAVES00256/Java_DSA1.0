

public class BinaryString {
    // print string which doesnot have consecutive 1 
    public static void binaryStr(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.charAt(0));

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) =='1' && str.charAt(i-1) == '1') {
                System.out.println("Consecutive 1's");
                return;
            }
            sb.append(str.charAt(i));
        }
        System.out.println(sb.toString());
        
        // for (int i = 1; i < str.length(); i++) {
        //     if (str.charAt(i) == str.charAt(i-1)) {
        //         if(str.charAt(i) == '1') {
        //             System.out.println("Consecutive 1's");
        //             return; // The return; statement immediately exits the binaryStr method when consecutive 1's
        //         } else {
        //             sb.append(str.charAt(i));
        //         }
        //     } else {
        //         sb.append(str.charAt(i));
        //     }
        // }
        // System.out.println(sb.toString());
    }

    public static void main(String[] args) {
        String str = "1010010001";
        binaryStr(str); 
    }
}