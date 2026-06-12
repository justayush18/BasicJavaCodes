import java.util.Scanner;
class MaxTries extends Exception{

    @Override
    public String getMessage() {
        return "getMessage";
    }

    @Override
    public String toString() {
        return "toString";
    }
}

public class ErrorPrac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter num for check your age : ");
        int x = sc.nextInt();
        if (x < 18){
            try{
                throw new MaxTries();
            }
            catch (Exception e){
                System.out.println(e.getMessage());
                System.out.println(e);
            }
        }
    }
}
