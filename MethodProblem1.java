public class MethodProblem1 {
    static void tableOf (int n){
        for (int i = 1;i <= 10 ;i++){
            System.out.printf("%d x %d = %d \n", n, i, n*i);
        }
    }

    public static void main(String[] args) {
        tableOf(17);
    }
}
