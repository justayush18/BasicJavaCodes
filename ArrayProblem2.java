public class ArrayProblem2 {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6};
        int num = 4;
        boolean isinit = false;
        for (int ele : arr){
            if (num == ele){
                isinit = true;
                break;
            }
        }
        if (isinit) // isinit == true
        {
            System.out.println("yes");
        }
        else { // isinit == false
            System.out.println("no");
        }
    }
}