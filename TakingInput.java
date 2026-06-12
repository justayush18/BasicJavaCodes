import java.util.Scanner;

public class TakingInput {
    public static void main(String[] args) {
        Scanner take = new Scanner(System.in);
        System.out.print("Enter number 1 : ");
        int first = take.nextInt();
        System.out.print("Enter number 2 : ");
        int second = take.nextInt();
        int third = first+second;
        System.out.println("Your ans is : " + third);
    }
}
