import java.util.Scanner;

public class AP1ReverseNumber {
    public static void main(String[] args) {
        //Reverse a number → Input 1234, Output 4321
        int rem=0, rev= 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number which you want to reverse : ");
        int a  = sc.nextInt();
        while(a > 0){
            rem = a%10;
            rev = (rev*10) + rem;
            a = a/10;
        }
        System.out.println("Reverse number : " + rev);
    }
}

