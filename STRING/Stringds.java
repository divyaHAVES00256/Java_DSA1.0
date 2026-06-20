import java.util.*;
public class Stringds{
    public static void stringprint(String name) {
        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            System.out.print(ch + " ");
            
        }   
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // String str = scan.nextLine();
        // int len = str.length();
        // for (int i = 0; i < len; i++) {
        //     char ch = str.charAt(i);
        //     System.out.print(ch + " ");  
        // }

        
        stringprint("ramya");

        
        // String str1 = "hello";
        // String str2 = "hello";
        // String str3 = new String("hello");
        // System.out.println(str1 == str2); //true..string pool..checks memory location
        // System.out.println(str1 == str3); //false
        // System.out.println(str1.equals(str3)); // true ... checks content



        // substring
        String str = "harry";
        System.out.println(str.substring(0, 2));


        // StringBuilder 
        StringBuilder sb = new StringBuilder("") ;
        for (char i = 'a'; i < 'z'; i++) {
            sb.append(i);
        }
        System.out.println(sb);

        
        String st = new String("") ;
        for (char i = 'a'; i < 'z'; i++) {
            st+=i;
        }
        System.out.println(st);


        String s = String.valueOf(222.777);// return string value
        System.out.println(s.getClass().getName()); //find datatype
        
    }
}