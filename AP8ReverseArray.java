public class AP8ReverseArray {
    public static void main(String[] args) {
        int []arr = {769,16,733,799,487};
        int temp;
        for (int i =0; i < arr.length/2;i++){
            temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }
        for (int ele : arr){
            System.out.print(ele + ", ");
        }
    }
}
