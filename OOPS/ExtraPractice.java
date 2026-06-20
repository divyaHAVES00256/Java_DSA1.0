public class ExtraPractice {
    public static void  main(String [] args) {
        car c = new car(); // allowed

        Vehicle v1 = new Vehicle(); // allowed
        // v1.wheels(); //Vehicle wheels depends

        Vehicle v2 = new car(); // allowed , here we have parent refrence and child as oject memry allocation but using it we cant acces child property
        v2.wheels(); //Cars has 4 wheels.. function overriding
        v2.speed(); //Speep is 45km per hr
        System.out.println(v2.color); //pink
        System.out.println(v2.name);

        // v2.engine();// error
        // System.out.println(v2.type); //error : cannot find symbol
       


    }
}
class Vehicle {
    String color = "pink";
    String name = "vehicle";

    void speed() {
        System.out.println("Speep is 45km per hr");
    }

    void wheels() {
        System.out.println("Vehicle wheels depends");
    }
}

class car extends Vehicle {
    String type = "Maruti";
    String name = "car";

    
    void wheels() {
        System.out.println("Cars has 4 wheels");
    }

    void engine() {
        System.out.println("Engine is 1.6L");
    }
}