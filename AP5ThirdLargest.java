public class AP5ThirdLargest {
    public static void main(String[] args) {
       int a=130,b=876,c=924;
       if (a > b && a > c){
           System.out.println(a);
       } else if (b > a && b>c) {
           System.out.println(b);
       }
       else {
           System.out.print(c);
       }
    }
}
