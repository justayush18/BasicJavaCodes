public class MethodProblem7 {

    static void reverseHalfPyramidInRecursion (int n ){
        if (n == 0){
            return;
        }
        for (int i = 0;i < n;i++){
            System.out.print("*");
        }
        System.out.println();
        reverseHalfPyramidInRecursion(n - 1);
    }

    public static void main(String[] args) {
        reverseHalfPyramidInRecursion(4);
    }
}
