public class arrayds{
    
    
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
        int arr[] = {7,1,5,3,6,4};
        // int arr[] = {1,2,3,4,5};
        // int arr[] = {5,4,3,2,1};

        System.out.println("Maximum profit : "+buysellSTOCK(arr));
        // System.out.println("sell index : "+sell_stock(arr));
        // System.out.println("buy index : "+buy_stock(arr));
    }
}