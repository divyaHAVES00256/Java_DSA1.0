public class teesst{

    public static void spaces_stars(int n, int i) {
        //spacse
            for (int j = 1; j <= n-i; j++) {
                System.out.print("- ");
            }

        //stars 
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("* ");
            }
            
            System.out.println();
    }
    
    public static void diamond(int n){
        //upper half
       for (int i = 1; i <= n; i++){
            spaces_stars(n,i);
       }

       //lower half
       for (int i = n; i >= 1; i--){
            spaces_stars(n, i);
       }
    }
   

    public static void main(String args[]){
    //    .hollow_rhobmus(5,12);

        diamond(4);

    }
}