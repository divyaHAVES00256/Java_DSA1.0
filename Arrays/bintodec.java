public class bintodec{

    public static int btd(int bin){
        int pow, decm, ld;
        pow = 0;
        decm = 0;
        while ( bin > 0) {
            ld = bin % 10;
            // decm = decm + ( ld * (int)Math.pow(2,pow));
            decm +=  ld * Math.pow(2,pow);
            pow ++;
            bin /= 10;


        } 
        return decm;
    }


    public static void main(String args[]){
        // int pow, decm, bin, ld;
        // pow = 0;
        // decm = 0;
        // bin = 110011001;
       
        // while ( bin > 0) {
        //     ld = bin % 10;
        //     decm += ld * Math.pow(2,pow);
        //     pow ++;
        //     bin /= 10;


        // } 

        System.out.print(btd(11001100));

        

    }
}