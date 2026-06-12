import java.util.Scanner;
public class AP17MainBank extends AP17Linked{
    public static void main(String[] args) {

        AP17MainBank ba = new AP17MainBank();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nWelcome to Swiss Bank");
            System.out.println("Choose Option for Further Process");
            System.out.println("1. Deposit Balance");
            System.out.println("2. Withdraw Balance");
            System.out.println("3. Check Balance");
            System.out.println("0. Exit");
            System.out.println();

            System.out.print("Enter Your Choice : ");
            choice = sc.nextInt();

            switch(choice){
                case 1 :
                    ba.deposit();
                    break;
                case 2 :
                    ba.withdraw();
                    break;
                case 3 :
                    ba.viewBalance();
                    break;
                case 0 :
                    System.out.println("Exiting...");
            }
        }while(choice != 0);
        sc.close();
    }
}
