import java.io.Console;
import java.util.*;

public class Job_Sequence {
    
    public static void main(String[] args) {
        int[] d = {2,1,2,1,1};
        int[] pro = {100, 19, 27, 25, 15};

        int[][] r = new int[d.length][3];

        for(int i = 0; i< d.length; i++){
            r[i][0]=i;
            r[i][1] = d[i];
            r[i][2]= pro[i];
        }

        // Sort profit in descending order
        Arrays.sort(r, (a, b) -> b[2] - a[2]);
        System.out.println(Arrays.deepToString(r));

        ArrayList<Integer> jobs = new ArrayList<>();

        int time = 0;
        int pro_max = 0;

        for(int i = 0; i<r.length; i++){
            int curr_d = r[i][1];
            System.out.println(curr_d);
            
            if(curr_d>time){
                jobs.add(i);
                time++;
                pro_max+=r[i][2];
            }
        }

        System.out.println(jobs);
        System.out.println(pro_max);
    }
}
