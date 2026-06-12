import java.util.Scanner;

public class KmIntoMiles {
    public static void main(String[] args) {
        Scanner length = new Scanner(System.in);
        System.out.println("Enter Kilometer  : ");
        int kilometer = length.nextInt();
        float result = kilometer * 0.621371f;
        System.out.println(result + " miles for your destination ");
    }
}
