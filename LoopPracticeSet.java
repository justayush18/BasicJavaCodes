public class LoopPracticeSet {
    public static void main(String[] args) {

        // prob1
//        int a =4;
//        for( int b = a; b > 0; b--)
//        {
//            for (int i = 0; i < b; i++)
//            {
//                System.out.print("*");
//            }
//            System.out.print("\n");
//        }

        // problem 2
//        int n = 3;
//        int sum = 0;
//        int i =1;
//        while (i < n){
//            sum = sum + (2*i - 1);
//            i++;
//        }
//        System.out.println("sum of odd number is : " + sum);

        // problem 3
//        int n = 3;
//        int sum = 0;
//        int i =1;
//        while (i <= n){
//            sum = sum + (2*i);
//            i++;
//        }
//        System.out.println("sum of even number is : " + sum);

        // problem 4
//        int i = 1;
//        int n = 10;
//        while (i <= 10)
//        {
//            System.out.printf("%d X %d = %d", n, i, i*10);
//            System.out.print("\n");
//            i++;
//        }

        // problem 5
//        int i = 10;
//        int n = 10;
//        while (1 <= i)
//        {
//            System.out.printf("%d X %d = %d", n, i, i*10);
//            System.out.print("\n");
//            i--;
//         }

        //problem 6+7+8
        // 5! = 5*4*3*2*1;
//        int fact = 1;
//        int i =1;
//        while (i <= 7)
//        {
//            fact = fact * i;
//            i++;
//        }
//        System.out.println(fact);

        // problem 9
        int i = 1;
        int addition =0;
        while ( i <= 10)
        {
            //System.out.println(i*4);
            addition = addition + i * 4;
            i++;
        }
        System.out.println(addition);
    }
}
