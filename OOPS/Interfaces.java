public class Interfaces {
    public static void main(String[] args) {
        // Create an instance of the interface
        Queen q1 = new Queen();
        q1.makeMove();

        // multiple inheritence
        Duck duck = new Duck(); 
        duck.walk(); 
        duck.swim(); 
    }
        
    

}

// define interface 
interface ChessPlayer {
    void makeMove();  //by default methods in interface is public
    void displayPlayerName();
}

class Queen implements ChessPlayer {
    public void makeMove() { 
        System.out.println("Queen is moving");
    } 
    public void displayPlayerName() {
        System.out.println("Magnus");
    }
    //hence we need to make it public here as methods have defauft access specifier
}

class King implements ChessPlayer {
    public void makeMove() { 
        System.out.println("King is moving");
    } 
    public void displayPlayerName() {
        System.out.println("D. Gukesh");
    }
    //we need to make it public here as methods have defauft access specifier
}

// implinenting multiple inheritence

// Declare the interfaces 
interface  Walkable{
    void walk();
}
interface Swimmable{
    void swim();
}
interface Flyable{
    void fly();
}

// Implement the interfaces in a class 
class Duck implements Walkable,Swimmable,Flyable{
    public void walk() {
        System.out.println("Duck is walking");
    }
    public void swim() {
        System.out.println("Duck is swimming");
    }
    public void fly() {
        System.out.println("Duck is flying");
    }
}




