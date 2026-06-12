public class MethodProblem3 {
    static int sumOfNaturalNumber (int n) {
        if (n==0){
            return 0;
        }
        return n + sumOfNaturalNumber(n - 1);
    }

    public static void main(String[] args) {
        //sumOfNaturalNumber(8); // --> not valid bcos method contain "int" not "void"
        System.out.println(sumOfNaturalNumber(9));
    }
}
