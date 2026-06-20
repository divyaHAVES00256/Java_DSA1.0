public class CopyConstructor {
    public static void main(String[] args) {
        Student S1 = new Student();
        S1.roll = 1;
        S1.name = "Rahul";
        S1.password = "gchgvcjh";

    // copy object s1 property to object s2
        Student S2 = new Student(S1); 
        System.out.println(S2.name+" "+S2.roll + " " + S2.password); //o/p : Rahul 1 null

        S1.roll  = 645;
        System.out.println(S2.roll); //o/p : 1

        S1.name  = "ram";
        System.out.println(S2.name); //o/p : Rahul

        S2.password = "ads";
        System.out.print(S2.password); //o/p : ads


       
    // Shallow Copy Constructor
        Student S3 = new Student();
        S3.marks[0] = 87;
        S3.marks[1] = 90;
        S3.marks[2] = 69;

        // Student S4 = new Student(S3); // Shallow Copy 
        // for (int i=0; i<3; i++) {
        //     System.out.print(S4.marks[i] + " "); // o/p : 87 90 69
        // }
        // System.out.println();

        // // change S3 .marks[0] = 90;
        // S3.marks[0] = 90;
        // for (int i=0; i<3; i++) {
        //     System.out.print(S4.marks[i] + " "); // o/p : 90 90 69 (changes reflected in shallow)
        // }
        // System.out.println();


    // deep copy constructor
        Student S5 = new Student();
        S5.marks[0] = 67;
        S5.marks[1] = 90;
        S5.marks[2] = 100;

        Student S6 = new Student(S5);
        for (int i=0; i<3; i++) {
            System.out.print(S6.marks[i] + " "); // o/p : 67 90 100
        }
        System.out.println();

        // change S5 .marks[0] = 90;
        S5.marks[0] = 90;
        for (int i=0; i<3; i++) {
            System.out.print(S6.marks[i] + " "); // o/p : 67 90 100 (no changes reflected in deep)
        }

    }
}

// make Pen class with attributes and function
class Student {
    String name;
    int roll;
    String password;
    int marks[];

//copy constructor
    // Student(Student S1) {
    //     this.name = S1.name;
    //     this.roll = S1.roll;
    // }

  //Shalllow copy constructor
    // Student(Student S3) {
    //     marks = new int[3];
    //     this.marks = S3.marks;
    //     this.name = S3.name;
    // }

  //Deep copy constructor
    Student(Student S5) {
        marks = new int[3];
        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = S5.marks[i];
        }
    }


    Student() {    
        marks = new int[3];
        System.out.println("Constructor is called..");
    }
}
