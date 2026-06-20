public class basic{
    static void name(String s, int count){
        if(count == 5) {
            return;
        }

        System.out.println(s);
        name(s, count+1);
    }

    static void count(int num, int c){
        if(c>num){
            return;
        }
        System.out.print(c);
        count(num, c+1);
    }
    static void countB(int num){
        if(num==0){
            System.out.print("counb" + num);
            return ;
        }
        
        countB(num-1);
        System.out.print(num);
    }

    static void countRev(int num, int i){
        if(i<1){
            return;
        }
        System.out.print(i);
        countRev(num, i-1);
    }

    static void countRevB(int num, int i){
        if(i>num){
            return;
        }
        
        countRevB(num, i+1);
        System.out.print(i);
    }
    public static void main(String[] args){
        String  s= "divya";
        int count = 0;

        // name(s, count);
        // count(5, 1);
        // countRev(5, 5);
        // countB(5);
        countRevB(5, 1);

    }
}