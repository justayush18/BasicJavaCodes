//import java.util.Scanner;
//
//class ayush extends Exception{
//
//
//    @Override
//    public String getMessage() {
//        return "You cannot enter 0 here for division";
//    }
//
//    public void or(){
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("enter value to perform Division");
//
//        System.out.println("enter value for A : ");
//        int a = sc.nextInt();
//        System.out.println("enter value for B : ");
//        int b = sc.nextInt();
//        if(b == 0) {
//            try {
//                throw new ayush();
//            } catch (Exception e) {
//                System.out.println(e);
//            }
//        }
//        else{
//            System.out.println(a/b);
//            }
//    }
//}
//
//
//public class ErrorPrac2 {
//    public static void main(String[] args){
//        ayush er = new ayush();
//        er.or();
//    }
//}

import java.util.Scanner;
public class ErrorPrac2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        if (b == 0){
            throw new ArithmeticException();
        }
        else {
            System.out.println(a/b);
        }
        sc.close();
    }
}