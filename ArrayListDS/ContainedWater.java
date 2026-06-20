import java.util.ArrayList;
public class ContainedWater {
    //1)BRUTE FORCE O(n^2)
    public static int mostWater(ArrayList<Integer> arr) {
        int maxWater = 0;
        for(int i = 0; i < arr.size()-1; i++) {
            for(int j = i + 1; j < arr.size(); j++) {

                int height = Math.min(arr.get(i),arr.get(j)); //height of the bar (select the smaller one from i and j height)
                int currWater = (j-i)*height;
                maxWater = Math.max(currWater, maxWater);   

               //or height of the bar (select the smaller one from i and j height)
                // if(arr.get(i) <= arr.get(j)) {
                //     //left is small
                //     water = (j-i)*(arr.get(i));
                // } else {
                //     //right is small
                //     water = (j-i)*(arr.get(j));
                // }
            }
        }
        return maxWater;  
    }

    //Two Pointer O (n)
    public static int mostWater2(ArrayList<Integer> arr) {
        int maxWater = 0;
        int lp = 0; //left ptr
        int rp = arr.size()-1; //right ptr
        while(lp < rp) {
            int ht = Math.min(arr.get(lp), arr.get(rp)); //  height of the bar = min bw lp n rp height
            int wt = rp-lp; //width of container
            int currWater = ht*wt;
            maxWater = Math.max(currWater, maxWater);


            //undate ptr
            if(arr.get(lp) < arr.get(rp)) {
                //left small
                lp++;
            } else {
                // right small
                rp--;
            }
        }
        return maxWater;  
    }
    public static void main(String[] args) {
        // int[] arr = {1,8,6,2,5,4,8,3,7};
        ArrayList<Integer> arr = new ArrayList<>();
        // arr.add(1);
        // arr.add(8);
        // arr.add(6);
        // arr.add(2);
        // arr.add(7);
        // arr.add(4);
        // arr.add(8);
        // arr.add(3);
        // arr.add(6);

        // arr.add(2);
        // arr.add(1);
        // arr.add(8);
        // arr.add(6);
        // arr.add(4);
        // arr.add(6);
        // arr.add(5);
        // arr.add(5);

        arr.add(8);
        arr.add(7);
        arr.add(2);
        arr.add(1);


        System.out.println(mostWater(arr));
        System.out.println(mostWater2(arr));
    }
}
