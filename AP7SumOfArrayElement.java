public class AP7SumOfArrayElement {
    public static void main(String[] args) {
        int []arr = {613,71,659,292,995,263};
        int sum  = 0;
        for (int ele : arr){
            sum += ele;
        }
        System.out.println(sum);
    }
}
