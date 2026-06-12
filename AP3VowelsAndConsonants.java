import java.util.Scanner;
//Count vowels and consonants in a string.
public class AP3VowelsAndConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your String to count how many Vowels and Constant You have in your String : ");
        String in = sc.nextLine();
        int vowels = 0, constant = 0;
        in = in.toLowerCase();
        for (int i =0;i < in.length();i++){
            char ch = in.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowels++;
            } else {
                constant++;
            }
        }
        System.out.println("number of constant : " + constant);
        System.out.println("number of vowels : " + vowels);

    }

}
