public class Exception2 {
    public static void main(String[] args) {

        int a = 90, b=0;
        try{
            System.out.println(a/b);
        }
        catch (Exception e){
            System.out.println("HaHa");
        }


       try{
           int[] arr = new int[-5];
           System.out.println(arr[0]);
       }
       catch (Exception e){
           System.out.println("HeHe");
       }
    }
}
