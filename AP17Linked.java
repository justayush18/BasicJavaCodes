import java.util.Scanner;

class AP17Linked{

        int balance;
        Scanner sc = new Scanner(System.in);

    void deposit (){

        System.out.println("Enter amount that you want to deposit : ");
        balance = sc.nextInt();
        System.out.println("Successfully added amount :  " + balance);

    }

    void withdraw(){
        System.out.println("Enter Your Amount that You have to be Withdraw : ");
        int amount = sc.nextInt();
        if ((balance == 0  || balance < amount)){
            System.out.println("Please Try Again ");

        }
        else {
            System.out.println("Successfully deducted amount :  " + amount);
            balance = balance - amount;
            System.out.println("Remain Amount : " + balance);
        }
    }

    void viewBalance(){
        if (balance != 0) {
            System.out.println("this is your balance : " + balance);
        }
        else {
            System.out.println("Please Try Again !");
        }
    }
}