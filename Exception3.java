import java.util.Scanner;

public class Exception3{

    public static void main(String[] args) {
        int i = 0;
        int n = 4;
        int[] arr = {15, 23, 37, 42, 59};
        while (i <= n) {
            try {
                int ind;
                Scanner sc = new Scanner(System.in);
                ind = sc.nextInt();
                System.out.println(arr[ind]);
                break;
            }
            catch (Exception e){
                i++;
                System.out.println("Error");
            }
        }
    }
}
