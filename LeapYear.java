import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        System.out.println("programme for Leap year");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Year : ");
        int year = sc.nextInt();
        if (year % 400 == 0)
        {
            System.out.println("leap");
        }
        else if (year % 100 == 0)
        {
            System.out.println("not leap");
        }
        else if (year % 4 == 0)
        {
            System.out.println("leap");
        }
        else
        {
            System.out.println("please try again");
        }
    }
}
