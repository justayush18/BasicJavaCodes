public class ArrayProblem8 {
    public static void main(String[] args) {
        // to see of this array is sorted or not.
        int[] arr = {1,26,354,454,56,76,8};
        boolean isit = true;
        for (int i =0;i < arr.length-1;i++){
            if (arr[i] > arr[i + 1]) {
                isit = false;
                break;
            }
            }
        if (isit){
            System.out.println("yes sorted");
        }
        else {
            System.out.println("No Not sorted");
        }
        }
    }
