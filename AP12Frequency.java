import java.util.Scanner;

public class AP12Frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int [] freq = new int[26];

        for (int i = 0; i < str.length();i++){
            char ch = str.charAt(i);
            int ind = ch - 'a';
            freq[ind]++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                char ch = (char) (i + 'a');
                System.out.println(ch + ": " + freq[i]);
            }
        }
    }
}
