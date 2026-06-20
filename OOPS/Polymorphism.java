
public class Polymorphism {
    public static void main(String[] args) {
        Addition add = new Addition();
        System.out.println(add.sum(1, 2));
        System.out.println(add.sum(1, 2, 3));
        System.out.println(add.sum((float)1.6, (float)2.7));

        Deer d = new Deer();
        d.eat();
       

    }
}

// make Pen class with attributes and function
class Addition {
    // compile polymorphism.. method overloading
    int sum(int a, int b, int c) {
        return a+b+c;
    }

    int sum(int a, int b) {
       return a+b;
    }

    float sum(float a, float b) {
        return a+b;
    }
}

//run polymorphism.. method overriding
class Animal {
    void eat() {
        System.out.println("eat food");
    }
}
class Deer extends Animal {
    void eat() {
        System.out.println("eats grass");
    }
}
