
abstract class Car{
    // load of object .. even before object created it will print o
    static{
        System.out.print("0");
    }

    // Car constructor
    public Car(String name) {
        super();
        System.out.print("2");
    }

    //object initializer of Car
    {
        System.out.print("3");
    }
}

public class BlueCar extends Car{
    // load of object .. even before object creation it wil print 1
    static{
        System.out.print("1");
    }

    //object initializer of BlueCar
    {
        System.out.print("4");
    }

    // BlueCar constructor
    public BlueCar() {
        super("blue");
        System.out.print("5");
    }
    public static void main(String[]gears) {
        
        new BlueCar();
    }
}