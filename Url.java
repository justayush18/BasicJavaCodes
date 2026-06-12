import java.util.Scanner;

public class Url {
    public static void main(String[] args) {
        System.out.println("type url");
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your url : ");
        String url = sc.next();

//        if (url.equals(".com")) // alternative way
//        {
//            System.out.println(".com -> commercial website");
//        }
//        else if (url.equals(".org"))
//        {
//            System.out.println(".org -> Organization Website");
//        }
//        else if (url.equals(".in"))
//        {
//            System.out.println(".in -> Indian Website");
//        }
//        else {
//            System.out.println("please try again");
//        }
        switch (url)
        {
            case ".com":
                System.out.println("commercial website");
                break;
            case ".org":
                System.out.println("Organization Website");
                break;
            case ".in":
                System.out.println("Indian Website");
                break;
            default:
                System.out.println("please try again");
        }
    }
}
