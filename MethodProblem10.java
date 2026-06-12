public class MethodProblem10 {
    // by iterative approach
    static int sumOfNaturalNumber (int n ){
        int sum = 0;
        for (int i = 0; i <= n; i++){
            sum += i;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(sumOfNaturalNumber(6));

    }
}
