public class AP10SortArray {
    public static void main(String[] args) {
        int [] a = {31,60,19,41,46};
        int len = a.length;
        System.out.println(a.length);
        for (int i = 0; i < len-1;i++){
            for (int j = 0;j < len-i-1;j++){
                if (a[j] > a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }
        for (int ele : a){
            System.out.print(ele + " ");
        }
    }
}
