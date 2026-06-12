import java.util.Scanner;

public class CentralLibrary extends BendLibrary {
    public static void main(String[] args) {
        int choice;

        do{
        System.out.println("Choose Option");
        System.out.println("1. Add Book ");
        System.out.println("2. Issue Book ");
        System.out.println("3. Return Book");
        System.out.println("0. Exit");

        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter your Option : ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("book has been added");
                break;

            case 2:
                System.out.println("you Issued the book");
                break;

            case 3:
                System.out.println("thank you for return book");
                break;

            case 0:
                System.out.println("Exiting...");
                break;
        }

        }while (choice != 0);

        BendLibrary b = new BendLibrary();
        b.checkUser();
        b.addBook();
    }
}
