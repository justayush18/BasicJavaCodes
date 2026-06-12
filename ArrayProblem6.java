public class ArrayProblem6 {
    public static void main(String[] args) {
        int [] ar = {12,45,67,43,56,78,23};
        int max = 0;
        for (int ele : ar){
            if (ele > max){
                max = ele;
            }
        }
        System.out.println(max);
    }
}
