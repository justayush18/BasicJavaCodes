import java.util.Scanner;
public class BoardResult {
    public static void main(String[] args) {

        System.out.println("Welcome ! here is your CBSE board result percentage Generator ");

        int totalNumOfSubject = 5;

        Scanner result = new Scanner(System.in);

        System.out.println("Enter your mark of MATHS subject : ");
        int maths = result.nextInt();
        System.out.println("Enter your mark for SCIENCE subject : ");
        int science = result.nextInt();
        System.out.println("Enter your mark for GEOGRAPHY subject : ");
        int geography = result.nextInt();
        System.out.println("Enter your mark for HINDI subject : ");
        int hindi = result.nextInt();
        System.out.println("Enter your mark for ENGLISH subject : ");
        int english = result.nextInt();

        int totalMarksOfSubject = maths+science+geography+hindi+english;
        System.out.println("your total marks are : " + totalMarksOfSubject);

        int percentage = totalMarksOfSubject/totalNumOfSubject;
        System.out.println("and here is your percentage : " +percentage+"%");

        if (percentage > 35) {
            System.out.println("Congrats !!!");
        }
        else
        {
            System.out.println("Better Luck Next Time");
        }
        
    }
}
