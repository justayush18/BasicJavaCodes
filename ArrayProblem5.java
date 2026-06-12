public class ArrayProblem5 {
    public static void main(String[] args) {
        int[] ar = {1, 2, 3, 4, 5, 6};
        int length = ar.length;
        int temp = 0;
        for (int i = 0; i < length / 2; i++) {
            temp = ar[i];
            ar[i] = ar[length - 1 - i];
            ar[length - 1 - i] = temp;
        }
        for (int ele : ar) {
            System.out.print(ele+", ");
        }
    }
}
