import java.util.Arrays;
import java.util.Scanner;

public class AP13Anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string : ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string : ");
        String str2 = sc.nextLine();

        str1 = str1.toLowerCase().replace(" ","");
        str2 = str2.toLowerCase().replace(" ","");

        if (str1.length() != str2.length()){
            System.out.println("invalid");
        }
        else {
            char [] arr1 = str1.toCharArray();
            char [] arr2 = str2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            if (Arrays.equals(arr1, arr2)){
                System.out.println("Valid Anagram");
            }
            else {
                System.out.println("Not an valid anagrams");
            }
        }
        sc.close();
    }
}
