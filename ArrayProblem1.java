public class ArrayProblem1 {
    public static void main(String[] args) {
        int [] number = {1,2,3,4,5,6};
        int sum = 0;
        for (int ele : number){
            sum = sum + ele;
        }
        System.out.println(sum);
    }
}
