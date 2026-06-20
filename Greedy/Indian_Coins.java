
import java.util.Arrays;
import java.util.Collections;

public class Indian_Coins {
    public static void main(String[] args) {
        //given canonnical coin system
        int [] coins = {1, 2, 5, 10, 20, 50, 100, 500, 2000};

        //sort in descending
        Integer[] arr = Arrays.stream(coins).boxed().toArray(Integer[]::new);
        Arrays.sort(arr, Collections.reverseOrder());

        int v = 4007;
        int count = 0;

        for(int i = 0; i<arr.length; i++){
            while (arr[i] <= v) {
                count++;
                v -= arr[i];
                System.out.println(arr[i]);
            }
        }

        System.out.println("count "+count);
    }
}
