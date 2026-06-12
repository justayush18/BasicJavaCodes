public class AP9FindDuplicates {
    public static void main(String[] args) {
        int [] arr = {451,4,960,309,911,80,4,960};
        for (int i = 0; i < arr.length; i++){
            for(int k = i +1; k< arr.length; k++){
                if(arr[i] == arr[k]){
                    System.out.print(arr[i] + ", ");
                }
            }
        }
    }
}
