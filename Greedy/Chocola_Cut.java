import java.lang.reflect.Array;
import java.util.Arrays;

public class Chocola_Cut {
    public static void minCost(int[]hc, int[]vc){
        //1 sort hc and vc in desecdnding
        Arrays.sort(hc); 
        Arrays.sort(vc); 

        for (int i = 0; i < hc.length / 2; i++) {
            int temp = hc[i];
            hc[i] = hc[hc.length - 1 - i];
            hc[hc.length - 1 - i] = temp;
        }
        for (int i = 0; i < vc.length / 2; i++) {
            int temp = vc[i];
            vc[i] = vc[vc.length - 1 - i];
            vc[vc.length - 1 - i] = temp;
        }
       System.out.println(Arrays.toString(hc));
       System.out.println(Arrays.toString(vc));
        //pointers
        int hp = 0, vp = 0;

        //cuts
        int hCut = 0, vCut = 0; //initially no cut

        int minCost = 0;

        while(hp < hc.length && vp < vc.length){
            //hp is larger or equal
            if(hc[hp]>=vc[vp]){
                minCost += hc[hp] * (vCut+1);
                System.out.println("hc cost" + minCost+ " hp " + hp);
                hCut++;
                hp++;
            }

            //vp is larger
            else{
                minCost += vc[vp] * (hCut+1);
                System.out.println("vc cost" + minCost+ " vp " + vp);
                vCut++;
                vp++;
            }
        }

        //leftout hp
        while(hp < hc.length){
            minCost += hc[hp] * (vCut+1);
            System.out.println("hc left cost" + minCost);
            hp++;
            hCut++;
        }
        //leftout vp
        while(vp < vc.length){
            minCost += vc[vp] * (hCut+1);
            System.out.println("vc left cost" + minCost);
            vCut++;
            vp++;
        }

        System.out.println(minCost + " hp " + hp+ " vp " + vp);
    }
    public static void main(String[] args) {
        int[] hc = {4, 1, 2};

        int[] vc = {5, 5, 5, 5, 5 };

        minCost(hc, vc);
    }
}
