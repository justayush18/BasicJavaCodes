import java.util.Scanner;

public class DetectNumberIsIntOrNot {
    public static void main(String[] args) {
        Scanner detect = new Scanner(System.in);
        System.out.println("Enter num and check its INT or not" );
        boolean check = detect.hasNextInt();
        System.out.println(check);

//        if (check)
//        {
//            System.out.println("Your Input is INT");
//        }
//         else
//        {
//            System.out.println("Your Input isn't INT");
//        } //(alternative)
    }
}
