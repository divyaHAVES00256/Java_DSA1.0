public class GetSet {
    public static void main(String[] args) {
        Pen p1 = new Pen();
 
       /*
       Error becus color is private
        p1.color("Pink");
        System.out.println(p1.color);
        */

    //    use getter and setter fuction to acces private property of object
        p1.setColor("red");
        System.out.println(p1.getColor()); //output red

        p1.setPrice(34);
        System.out.println(p1.getPrice());


    }
}

// make Pen class with attributes and function
class Pen {
    private String color;
    private int price;

    // these get and set fuction name can be anything not specifically getColor or setColor
    String getColor() {
        return this.color;
        // return color; .. can also be 
    }

    int getPrice() {
        return this.price;
    }

    void setColor(String ncolor) {
        this.color = color; 
        System.out.println("0"+color); //output 0null 

        this.color = ncolor;
        System.out.println("0"+color); //output 0red

        // "this" used to refer to the current object ie p1
        // color = newColor; we can use it too
    }

    

    void setPrice(int newPrice) {
        this.price = newPrice;
        // price = newPrice;
    }
}
