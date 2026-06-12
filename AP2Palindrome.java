public class AP2Palindrome {
    public static void main(String[] args) {
        String original = "madam";
        StringBuilder stringBuilder = new StringBuilder(original);
        String reversed = stringBuilder.reverse().toString();

        if (original.equalsIgnoreCase(reversed)){
            System.out.println("This word or sentence is PALINDROME ");
        }
        else {
            System.out.println("Please Try Again");
        }

    }
}
