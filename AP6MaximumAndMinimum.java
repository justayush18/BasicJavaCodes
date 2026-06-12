public class AP6MaximumAndMinimum {
    public static void main(String[] args) {
        //Find maximum and minimum element in an array.
        int [] arr = {88,15,313,132,580,149,263};
        int max = arr[0];
        int min = arr[0];
        for (int j : arr) {

            if (j > max) {
                max = j;
            } else if (j < min) {
                min = j;
            }

        }
        System.out.println(max);
        System.out.println(min);
    }
}
