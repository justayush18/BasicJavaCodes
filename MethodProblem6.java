import java.util.Scanner;
public class MethodProblem6 {
    static float ubt(float...arr){
        float avg = 0;
        for (float ele : arr){
            avg += ele;
        }
        return avg;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float total = ubt(1,2,3,4,5);
        float result = sc.nextFloat();
        float m = total/result;
        System.out.println(m);
    }
}
