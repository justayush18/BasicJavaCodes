import java.util.Scanner;

public class Exception4 extends Exception {
    public String toString(){
        return "Error";
    }

    public static void main(String[] args) {
        Exception4 e4 = new Exception4();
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
                System.out.println(e4.toString());
            }
        }
    }
}
