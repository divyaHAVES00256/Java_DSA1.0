public class AccessMod {
    public static void  main(String [] args) {
        Bank  myAct  = new  Bank ();
        
        // name is public hence can be accessed from any class
        myAct.name = "ram";

        // myAct.password = "gfdfg";  not possible becos password is private

        // we can only set password using setPassword
        myAct.setPassword("gfdfg");

        // System.out.println(myAct.password); mot possible
    }
}

class Bank {
    public String name;
    private String password;
    
    // private can only be accessed within the class
    void setPassword (String newpassword) {
        password = newpassword;
    }
}

// Access Modifiers for class 

//1 .. private class canot be top but allowed as nested
// private class Pen{
// }

// class Pen{
//     private class Goldex{
//     }
// }

//2.. public class have the same name as file name but allowed as nested
// public class pen{
// }

// class Pen {
//     public class Goldex{
//     }
// }

// A class declared without an access modifier has default (package-private) access, meaning it is accessible only within its own package.
// Both top-level and nested classes can be declared with the default access modifier

// You cannot declare a top-level class as private. It can only be public or package-private (default).
// You can declare a nested class as private.

// You cannot declare a top-level class as protected but nested are allwoed



