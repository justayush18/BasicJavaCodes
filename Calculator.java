import java.util.InputMismatchException;
import java.util.Scanner;

class Calculator extends Exception{

    double a,b;
    Scanner sc = new Scanner(System.in);
    public String toString() {
        return "Error";
    }

    public void addition()throws Calculator, InputMismatchException{
        System.out.print("Enter First Value : ");
        a = sc.nextDouble();
        System.out.print("Enter Second Value : ");
        b = sc.nextDouble();
        double c = a+b;
        if ((a > 100000) || (b > 100000)){
            throw new Calculator();
        }
        System.out.println("Answer : " + c);
    }

    public void subtraction () throws Calculator, InputMismatchException{
        System.out.print("Enter First Value : ");
        a = sc.nextDouble();
        System.out.print("Enter Second Value : ");
        b = sc.nextDouble();
        double c = a-b;
        if ((a > 100000) || (b > 100000)){
            throw new Calculator();
        }
        System.out.println("Answer : " + c);
    }

    public void multiplication () throws Calculator, InputMismatchException {
        System.out.print("Enter First Value : ");
        a = sc.nextDouble();
        System.out.print("Enter Second Value : ");
        b = sc.nextDouble();
        double c = a*b;

        if ((a > 7000) || (b > 7000)){
            throw new Calculator();
        }

        System.out.println("Answer : " + c);
    }

    public void division () throws Calculator, InputMismatchException, ArithmeticException{
        System.out.print("Enter Value of Numerator : ");
        a = sc.nextDouble();
        System.out.print("Enter Value of Denominator : ");
        b = sc.nextDouble();
        double c = a/b;
        if ((a > 100000) || (b > 100000)){
            throw new Calculator();
        }

        System.out.println("Answer : " + c);

    }
}