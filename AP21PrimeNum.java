import java.util.Scanner;
public class AP21PrimeNum {

    void isPrime(int n ){
        if (n <=1){
            return;
        }
        for (int i = 2; i < n/2; i++){
            if (n % i == 0){
                return;
            }
        }
        System.out.print(n + ", ");
    }

    public static void main(String[] args) {
        AP21PrimeNum ap = new AP21PrimeNum();
        Scanner sc = new Scanner(System.in);
        System.out.print("Start num : ");
        int start = sc.nextInt();
        System.out.print("End num : ");
        int end = sc.nextInt();
        for (int i = start; i <= end; i++){
            ap.isPrime(i);
            }
        }
    }

