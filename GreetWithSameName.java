import java.util.Scanner;

public class GreetWithSameName {
    public static void main(String[] args) {
        Scanner greet = new Scanner(System.in);
        System.out.print("Write Your Name : ");
        String name = greet.next();
        System.out.println("Hello " + name + " Have a nice day");
    }
}
