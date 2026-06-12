import java.util.Random;
import java.util.Scanner;

public class RPS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rm = new Random();
        // 1 for rock
        // 2 for scissors
        // 3 for paper
        System.out.println("Enter number between 1, 2 and 3");
        int userin = sc.nextInt();
        int compin = rm.nextInt(1, 4);

        if (userin == compin) {
            System.out.println("DRAW");
        }
            else if (userin == 1 && compin == 2 || userin == 2 && compin == 3 || userin == 3 && compin == 1)
        {
            System.out.println("YOU WIN");
            System.out.println("COMPUTER INPUT WAS : " + compin);
        }
            else
        {
            System.out.println("COMPUTER WIN AND COMPUTER OUTPUT WAS : " + compin);
        }
    }
}
