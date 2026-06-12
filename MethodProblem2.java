public class MethodProblem2 {
    static void starPatternNormal (int t)
    {
        for (int i = 0; i <= t;i++){
            for (int j = 0;j < i;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        starPatternNormal(4);
    }

}
