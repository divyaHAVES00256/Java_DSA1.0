public class LargestString {
    public static void main(String[] args) {
        String[] fruits = {"apple", "mango", "pineapple", "z"};
        String larString = fruits[0];

        for  (int i = 0; i < fruits.length; i++){
            if (larString.compareTo(fruits[i])< 0){
                larString = fruits[i];
            }
        }

        System.out.println(larString);

    }
    

}