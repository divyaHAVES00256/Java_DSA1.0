
public class Keywords {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.course = "CSE";
        // System.out.println(s1.setName("Ram"));

        // We have not set the course for s2 ... 
        // But since course is static, it will be inherited from s1
        Student s2 = new Student();
        System.out.println(s2.course); //o/p : CSE

        Student s3 = new Student();
        System.out.println(s3.calmarks(90, 89));  


        Horse h1 = new Horse();
        System.out.println(h1.legs);


    }
}
// Statc keyword
class  Student {
    String name;
    
    //make a property static..
    static String course;

    public String setName(String name) {
        this.name = name;
        return name;
    }

    // static function 
    static int calmarks(int math, int chem) {
        return math + chem;
    }
}

// Super keyword

class Animal {
    int legs;
    Animal() {
        System.out.println("Animal");
    }
}


class Horse extends Animal {
    
    Horse() {
        
        // if you want to call it explicitly super(), it must be the first line in the constructor.
        //must be placed inside of a method or constructor and not use it outside them
        super(); //// This is optional since it's called implicitly

        super.legs = 2;//set up property value of immediate paret
        System.out.println("Horse");
    }
}



