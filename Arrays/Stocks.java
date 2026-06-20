public class Stocks{
    //m1)
    //get the index of the (loewst) buying stocks
    public static int buy_stock(int array[]){
        int min_stock = Integer.MAX_VALUE;
        int buy_ind = 0;
        for (int i = 0; i <array.length; i++){ 
            if (min_stock>array[i]) {
                min_stock = array[i];
                buy_ind = i;
            }
        }
        return buy_ind;   
    } 
    // get the index of the (maximum) selling stocks
    public static int sell_stock(int array[]) {
        int max_stock = Integer.MIN_VALUE;
        int sell_ind = 0;
        for (int i = buy_stock(array); i<array.length; i++){
            if(max_stock<array[i]) {
                max_stock = array[i];
                sell_ind = i;
            }
        }
        return sell_ind;
    }
    //find maximum profit 
    public static int max_profit(int array[]){
        int profit = array[sell_stock(array)] - array[buy_stock(array)];

        if (profit > 0) {
            return profit;
        }
        return 0;
    }


    //m2)
    //find maximum profit 
    public static int buysellSTOCK(int prices[]){
        int buy_min = Integer.MAX_VALUE;
        int max_profit = 0; 
        for (int i = 0; i < prices.length; i++) {
            if (buy_min < prices[i]){ //profit
                int profit = prices[i] - buy_min; //current profit
                max_profit = Math.max(profit, max_profit); //overall max profit
            } else {
                buy_min = prices[i];
            }
        } 
        return max_profit;
    }
    public static void main(String args[]) {
        // int arr[] = {7,1,5,3,6,4};
        // int arr[] = {1,2,3,4,5};
        int arr[] = {5,4,3,2,1};

        System.out.println("Maximum profit : "+max_profit(arr));
        // System.out.println("sell index : "+sell_stock(arr));
        // System.out.println("buy index : "+buy_stock(arr));
    }
}