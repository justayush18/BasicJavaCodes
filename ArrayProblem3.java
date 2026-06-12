public class ArrayProblem3 {
    public static void main(String[] args) {
        float [] number = {1,2,3,4,5,6};
        float sum = 0;
        for (float ele : number){
            sum += ele;
        }
        System.out.println(sum / number.length);
    }
}
