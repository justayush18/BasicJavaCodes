import java.util.Scanner;

public class IncomeAndTax {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int income;
        System.out.print("enter your income : ");
        income =  sc.nextInt();
        if (income <= 250000)
        {
            System.out.println("no tax for you!");
        }
        else if (income <= 500000) {
            System.out.println("5% tax applied");
        }
        else if (income <=1000000) {
            System.out.println("10% tax applied");
        }
        else if (income > 1000000){
            System.out.println("30% tax applied");
        }
        else
        {
            System.out.println("Please try again!");
        }
    }
}
