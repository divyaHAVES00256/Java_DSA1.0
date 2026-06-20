public class Abstraction {
    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk(); 

        // we can not create an object of abstract Animal class directly
        // Animal a1 = new Animal(); // This will give error

        // construtor
        square s1 = new square();
        System.out.println(s1.sides); //o/p default for allobjects: 8 

        s1.changeside();
        System.out.println(s1.sides); //o/p 4

        scalantri t1 = new scalantri();


       
    }
}
//construstor in abstract class
abstract class Shapes {
    int sides;
    // constructor in abstract class
    Shapes() {
        sides = 8; //default all object will have this side value
        System.out.println("Shape is created");
    }
}

class triangle extends Shapes {
// triangle contrustor
    triangle() {
        System.out.println("triangle is created");
    }

    void changeside() {
        sides = 3;
    }
}

class scalantri extends triangle {
    //scalan tri contructor
    scalantri() {
        System.out.println("Scalan tri is created");
    }
}

class square extends Shapes {
    void changeside() {
        sides = 4;
    }
}

// create abstract of class
abstract class Animal {
    // non abstract method
    void eat() {
        System.out.println("animal eats");
    }

    // non abstract method.. we dont write implementation
    abstract void walk();
}

// subclass of Animal
class Horse extends Animal {
    // implementation of abstract method is must in subclass    
    void walk() {
        System.out.println("horse is walking");
    }

}

class Dog extends Animal {
    // implementation of abstract method is must in subclass    
    void walk() {
        System.out.println("dog is walking");
    }
}

