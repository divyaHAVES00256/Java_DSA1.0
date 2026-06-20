



public class Inheritence {
    public static void main(String[] args) {
        Rectangle R1 = new Rectangle();
        R1.side(); //single inherited property..

        Dog d1 = new Dog();
        d1.breath(); // multiple inherited property..
        
    }
}

// base class
class Quadrilateral {
    int sides;
    void side() {
        System.out.println(4 + " sides");
    }
}

// derived class
class Rectangle extends Quadrilateral {
    int length;
    int width;
    void area() {
        System.out.println("Area of rectangle is " + length * width);
    }
}

class Animal {
    void eat() {
        System.out.println("Eating...");
    }

    void breath() {
        System.out.println("breathing..");
    }
}

class Mammals extends Animal {
    void legs() {
        System.out.println("Mammals have legs");
    }
}

class Dog extends Mammals {
    void bark() {
        System.out.println("Barking..");
    }
}