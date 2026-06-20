import java.util.*;
public class Practice {
    public static Complex getInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the real part: ");
        double real = sc.nextDouble();

        System.out.print("Enter the imaginary part: ");
        double imaginary = sc.nextDouble();

        return new Complex(real, imaginary);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Complex c1 = getInput();
        Complex c2 = getInput();

        Complex Add = c1.sum(c2);
        Complex Sub = c1.diff(c2);
        Complex Mult = c1.product(c2);

        System.out.println("Sum : " + Add.real + " + " + Add.imaginary + "i");
        System.out.println("Difference : " + Sub.real + " + " + Sub.imaginary + "i");
        System.out.println("Product : " + Mult.real + " + " + Mult.imaginary);   
    }
}

class Complex {
    double real; //real part
    double imaginary; // imaginary part

    public Complex(double a, double b) {
        this.real = a;
        this.imaginary = b;
    }

    public Complex sum(Complex other) {
        return new Complex((this.real + other.real), (this.imaginary + other.imaginary));
    }

    public Complex diff(Complex other) {
        return new Complex((this.real - other.real), (this.imaginary - other.imaginary));
    }

    public Complex product(Complex other) {
        double realP = this .real*other.real - this.imaginary*other.imaginary;
        double imaginaryP = this.real*other.imaginary + this.imaginary*other.real;
        return new Complex (realP, imaginaryP);
    }


    // public String toString() {
    //     return this.real + " + " + this.imaginary + "i";
    // }   
}