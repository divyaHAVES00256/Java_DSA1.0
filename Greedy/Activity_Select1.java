import java.util.*;
public class Activity_Select1{
    public static void activitySelect(int[] id, int[] st, int[] et){
        //given they are sorted by end time
        //apprach: select act which end jaldi (hence start will be 0th)
        int act=1;

        int len = id.length;

        //min end and its corresponding start
        int start = st[0];
        int end = et[0];

        System.out.println("initial : Activity " + id[0] + " selected with start time " + start + " and end time " + end);

        while(end != -1){
            //set end to start
            start = end;

            boolean found = false;

            //find next activity for new start
            for(int i = 0; i<st.length; i++){

                //find end
                //select first act which will have start time greater than or equal to previous end time
                if(start <= st[i]){
                    found = true;
                    act++;
                    end = et[i];
                    System.out.println("Activity " + id[i] + " selected with start time " + st[i] + " and end time " + et[i]);
                    break;
                }
            }
            if(found == false){
                end = -1; //no more activities found
            }
        }

        System.out.println("Total activities selected: " + act);
        
    }
    //
    //non sorted end time
    public static void activitySelect2(int[] id, int[] st, int[] et){
        int[][] arr = new int[id.length][3];
        for(int i = 0; i<id.length; i++){
            arr[i][0] = id[i]; //activity id
            arr[i][1] = st[i]; //start time
            arr[i][2] = et[i]; //end time
        }

        //sort2d array it on the basis of end point
        Arrays.sort(arr, Comparator.comparingDouble(o -> o[2]));

        int maxact = 1;

        ArrayList<Integer> act = new ArrayList<>();
        act.add(0);

        int lastend = arr[0][2];

        for(int i = 1; i<id.length; i++){

            if(arr[i][1]>= lastend){
                System.out.println("Activity " + arr[i][0] + " selected with start time " + arr[i][1] + " and end time " + arr[i][2]);
                maxact++;
                act.add(i);
                lastend = arr[i][2];
            }
        }

        System.out.println("Total activities selected: " + maxact);
        


    }
    public static void main(String[] args) {
        int [] id = {4, 0, 2, 1, 3, 5};
       
        int [] st = {8, 1, 0, 3, 5, 5};

        int [] et = {9, 2, 6, 4, 7, 9};

        // activitySelect(id, st, et);

         activitySelect2(id, st, et);
    }
}