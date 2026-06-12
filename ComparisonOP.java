import java.util.Scanner;

public class ComparisonOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 21;
        System.out.println("enter your number to check whether number is greater or not");
        int a = sc.nextInt();

        if (a >= num)
        {
            System.out.println("Greater");
        }
        else
        {
            System.out.println("Not");
        }

    }
}
