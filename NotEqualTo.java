import java.util.Scanner;

public class NotEqualTo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entered Password : ");
        String entered = sc.next();
        String current_password = "12345";
        System.out.println(current_password);

        if (!entered.equals(current_password))
        {
            System.out.println("better luck next time");
        }
        else {
            System.out.println("all right");
        }
    }
}
