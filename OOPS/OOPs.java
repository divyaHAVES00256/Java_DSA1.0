public class OOPs {
    public static void main(String[] args) {
        // create Pen object p1 
        Pen p1 = new Pen();

        // setcolor for p1
        p1.setColor("red");
        // print color of p1 
        System.out.println(p1.color);

        p1.setPrice(56);
        System.out.println(p1.price);

        // change color again
        p1.setColor("blue");
        System.out.println(p1.color);

        // change color without function
        p1.color = "orange";
        System.out.println(p1.color);  

        test t = new test();
        test.changeb();
        System.out.println(test.x + test.y);
        


    }
}

class test {
    static int x = 10;
    static int y;
    static void changeb() {
        y = x * 2;
    }
}

// make Pen class with attributes and function
class Pen {
    String color;
    int price;

    void setColor(String newColor) {
        color = newColor;
    }

    void setPrice(int newPrice) {
        price = newPrice;
    }
}
