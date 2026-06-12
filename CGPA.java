import java.util.Scanner;

public class CGPA {
    public static void main(String[] args) {
        System.out.println("here is your all sem CGPA generator");
        int numOfSem = 6;
        Scanner sgpa = new Scanner(System.in);
        System.out.println("Enter your 1st sem sgpa :");
        float first = sgpa.nextFloat();
        System.out.println("Enter your 2st sem sgpa :");
        float second = sgpa.nextFloat();
        System.out.println("Enter your 3st sem sgpa :");
        float third = sgpa.nextFloat();
        System.out.println("Enter your 4st sem sgpa :");
        float fourth = sgpa.nextFloat();
        System.out.println("Enter your 5st sem sgpa :");
        float fifth = sgpa.nextFloat();
        System.out.println("Enter your 6st sem sgpa :");
        float sixth = sgpa.nextFloat();
        
        float totalSgpaOfAllSem = first+second+third+fourth+fifth+sixth;
        float cgpa = totalSgpaOfAllSem/numOfSem;
        System.out.println("You get : " +cgpa+ "CGPA");

        if (cgpa > 3.0)
        {
            System.out.println("Congrats!!!");
        }

        else
        {
            System.out.println("Better luck next time!!");
        }
    }
}
