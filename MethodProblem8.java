public class MethodProblem8 {

    static void halfPyramidInRecursion (int n ){
        if (n == 0){
            return;
        }
        halfPyramidInRecursion(n - 1);
        for (int i = 0;i < n;i++){
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        halfPyramidInRecursion(4);
    }
}
