public class ArrayProblem7 {
    public static void main(String[] args) {
        int [] ar = {45,67,43,56,78,23,12};
        int min = ar[0];
        for (int ele : ar){
            if(ele < min){
                min = ele;
            }
        }
        System.out.println(min);
    }
}
