import java.util.Scanner;

public class ConditionalStatement1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float first,second,third,total,percentage;
        System.out.println("enter mark for sub first");
        first = sc.nextInt();
        System.out.println("enter mark for sub second");
        second = sc.nextInt();
        System.out.println("enter mark for sub third");
        third = sc.nextInt();

        total = first+second+third;
        percentage = (total/300)*100; // main logic

        if (first >= 33 && second >= 33 && third >= 33 && percentage >= 40)
        {
            System.out.println("pass");
        }
            else {
            System.out.println("fail !");
        }
        }
    }

