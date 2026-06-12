public class MethodPrac {
    public static int mySum (int a, int b){
        int c = a + b;
        return c;
        // return a+b; //also valid
    }

    public static void main(String[] args) {
        int x=10, y=12, z;
        z = mySum(x, y);
        System.out.println("here is your addition for 10 and 12 is : " + z);
       /* System.out.println("here is your addition for 10 and 12 is : " + mySum(x, y));
         alternative, no need of z variable and direct call of mySum method ;
        */
    }
}
