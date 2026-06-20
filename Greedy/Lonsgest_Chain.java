import java.util.Arrays;
import java.util.Comparator;

public class Lonsgest_Chain {
    public static void main(String[] args) {
        int[][] pairs = {
            {5, 24},
            {39, 60},
            {27, 40},
            {5, 28},
            {50, 90}
        };
        // System.out.println(Arrays.deepToString(pairs));

        //sort array on the basis of y
        Arrays.sort(pairs, Comparator.comparingDouble(o->o[1]));

        int least_y = pairs[0][1];
        System.out.println("x " + pairs[0][0] + " y " + least_y);
        int chain = 1;

        int i = 1;
        while(i<pairs.length){
            int x = pairs[i][0];

            if(x>least_y){
                least_y = pairs[i][1];
                chain++;
                System.out.println("x " + x + " y " + least_y);
            }

            i++;
        }

        System.out.println("max len chain of piars :  " + chain);
    }
}
