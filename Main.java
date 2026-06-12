import java.util.Scanner;

public class Main extends Calculator {
    public void plus(){
        try{
            addition();
        }
        catch(Calculator e){
            System.out.println(e);
        }
        finally {
            System.out.println("Thank you ! for Using my Program");
        }
    }

    public void minus(){
        try{
            subtraction();
        }

        catch (Calculator e)
        {
            System.out.println(e);
        }
        finally {
            System.out.println("Thank you ! for Using my Program");
        }
    }

    public void into(){
        try{
            multiplication();
        }

        catch (Calculator e)
        {
            System.out.println(e);
        }
        finally {
            System.out.println("Thank you ! for Using my Program");
        }
    }

    public void split(){
        try{
            division();
        }
        catch (Calculator e)
        {
            System.out.println(e);
        }
        finally {
            System.out.println("Thank you ! for Using my Program");
        }
    }

        public static void main (String[]args){
            Main calc = new Main();
            int choice;
            do {

                System.out.println("\nChoose Option\n");
                System.out.println("1 - Addition");
                System.out.println("2 - Subtraction");
                System.out.println("3 - Multiplication");
                System.out.println("4 - Division");
                System.out.println("0 - Exit");

                Scanner sc = new Scanner(System.in);
                System.out.println();
                System.out.print("Enter Choice : ");
                choice = sc.nextInt();
                System.out.println();

                switch (choice) {
                    case 1:
                        calc.plus();
                        break;

                    case 2:
                        calc.minus();
                        break;

                    case 3:
                        calc.into();
                        break;

                    case 4:
                        calc.split();
                        break;

                    case 0:
                        System.out.println("Exiting.....");
                        System.out.println();
                        break;

                    default:
                        System.out.println("Invalid Input");

                }
            } while (choice != 0);

            System.out.println("'Thank you Visit Again'");
        }
}
