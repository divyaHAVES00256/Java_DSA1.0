
import java.util.Arrays;
import java.util.Comparator;

public class Fractional_Knapsack {
    public static void frac_knap(double[] w, double[] v, double cap){
        //find ration
        double[] r = new double[w.length];

        for(int i = 0; i<r.length; i++){
            r[i] = v[i]/w[i];
        }

        //sort the ration in decreasing order with corresponding id
        double[][] newr = new double[r.length][2];
        for(int i = 0; i<r.length; i++){
            newr[i][0] = i;
            newr[i][1] = r[i];
        }
        Arrays.sort(newr, Comparator.comparingDouble((double[] o) -> o[1]).reversed());

       //print lall the element of newr
        //System.out.println(Arrays.deepToString(newr));
        
        double totVal = 0;
        
        int len = newr.length;

        //loop through the newr array
        for(int i = 0 ; i<len; i++){
           
            //capacity is greater than/ equals weigth
            if(cap >= w[(int)newr[i][0]]) {
                // System.out.println("Adding item with weight: " + w[(int)newr[i][0]] + " and value: " + newr[i][1] + "capacity: " + cap);
                
                totVal  += v[(int)newr[i][0]];
                cap -= w[(int)newr[i][0]];
            } else {
                // System.out.println("Adding item with weight: " + w[(int)newr[i][0]] + " and value: " + newr[i][1] + "capacity: " + cap);

                 //capacity is less than weiegth
                 totVal += newr[i][1] * cap;
                 break; // exit the loop as we can't add more items

            }
        }
    
        

        System.out.println("Total Value: " + totVal);
    }

    public static void main(String[] args) {
        double[] w = {20,10,30}; //weights
        double[] v = {100,60,120}; //values
        double cap = 50; //capacity

        frac_knap(w, v, cap);
    }
}
