public class Constructor {
    public static void main(String[] args) {
        // create Pen object p1 , p2, p3 

    // calling constructor with argument..
        Pen p1 = new Pen("goldex", 476);
        System.out.println(p1.color + " " + p1.price);
        // System.out.println(p1.color );
        // System.out.println(p1.price);

        Pen p2 = new Pen("red");
        System.out.println(p2.color + " " + p2.price);


    // calling constructor with no argument..
        Pen p3 = new Pen();
    }
}

// make Pen class with attributes and function
class Pen {
    String color;
    int price;
//cnstructor initialization with parameters 
    Pen(String ncolor, int nprice) {    
        color = ncolor;
        this.price = nprice;
    }

    Pen(String color) {    
        this.color = color;    
    }

//cnstructor initialization with no parameters 
    Pen() {    
        System.out.println("Constructor is called..");
    }
}



