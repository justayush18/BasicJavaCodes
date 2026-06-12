import java.util.Scanner;
//Write a tawa program to demonstrate syntax, logical 8 runtime errors!
public class Exception1 {
    public static void main(String[] args) {


        // syntax error
        // int a = 90 // is logical error cause of ";"

        // logical error
        /*int a = 0;
         if (a > 18){}  is logical error because it does not make sense
         */

        // runtime exception
        //1
        /* int a = 90;
        Scanner sc  =  new Scanner(System.in);
        int b = sc.nextInt();
        System.out.println(a/b);
        // it will throw error of / zero if user enter 0 as b
         */

        //2

//        int []arr  = new int[5];
//        arr[0] = 24;
//        arr[1] = 54;
//        arr[2] = 46;
//        arr[3] = 67;
//        arr[4] = 89;
//        int in;
//        Scanner sc = new Scanner(System.in);
//        in = sc.nextInt();
//        System.out.println(arr[in]); //Index 7 out of bounds for length 5

        // 3
//        String s = null;
//        System.out.println(s.length()); // Cannot invoke "String.length()" because "s" is null

        // 4

//        String s = "ayush";
//        int con = Integer.parseInt(s);
//        System.out.println(con);// NumberFormatException

        // 5
//        String s = "ayush";
//        System.out.println(s.charAt(9)); // Index 9 out of bounds for length 5

        // 6

//        int[] arr = new int[-5];
//        System.out.println(arr[0]); // illegal Argument Exception

        // 7
//        Scanner sc = new Scanner(System.in);
//        int num = sc.nextInt();  // If you enter "abc", Runtime error: InputMismatchException
//        System.out.println(num);

    }
}

