import java.util.Scanner;

public class PS2EncryptAndDecrypt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to convert in Encrypt:");
        int x = sc.nextInt();
        int y = ++x+7;
        int z = --x-7;
        System.out.println(y);
        System.out.println(y-8);

    }
}
