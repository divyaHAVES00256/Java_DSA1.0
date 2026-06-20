import java.util.ArrayList;
public class Basics {
    public static void reverseAL(ArrayList<Integer> list){
        System.out.println("Reverse");
        for(int i=list.size()-1; i>=0; i--) {
            System.out.print(list.get(i)+" ");
        }
    }

    public static int maxAL(ArrayList<Integer> list){
        int max = Integer.MIN_VALUE;
        for(int i=0; i<list.size(); i++) {
            // if(list.get(i) > max){
            //     max = list.get(i);
            // }

            max = Math.max(max, list.get(i));
        }
        return max;
    }

    public static void swapAL(ArrayList<Integer> list, int i, int j) {
        System.out.println("Swap");
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
        System.out.println(list);
    }




    public static void main(String[] args) {
        //define arraylist
        ArrayList<Integer> list = new ArrayList<>();

        //add
        list.add(1);
        list.add(2);
        list.add(0);
        list.add(3);
        list.add(8);
        System.out.println(list);

        // //get ele from index
        // System.out.println(list.get(0));

        // //remove ele from index
        // list.remove(1);
        // System.out.println(list);

        //set ele at index
        // list.set(1, 8);
        // list.add(1, 2);
        // System.out.println(list);

        // //contains
        // System.out.println(list.contains(2));

        // //Iterate arraylist
        // System.out.println("Iterate");
        // for (int i = 0; i < list.size(); i++) {
        //     System.out.print(list.get(i)+" ");
        // }

        //swap
        swapAL(list, 0, 3);
        System.out.println(list);
        
    }
}