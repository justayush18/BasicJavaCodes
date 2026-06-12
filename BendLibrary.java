import java.util.Scanner;

class BendLibrary {
    Scanner sc = new Scanner(System.in);
    int nob = 0;
    String[] mainBook = new String[50];
    String user;
    String[] user_db = {"ayush", "anirban", "sager", "ash", "Waleed", "hatim", "harsh", "kartik", "prince"};


    void checkUser() {
        user = sc.nextLine();
        for (int i = 0; i < user_db.length; i++) {
            if (user.equalsIgnoreCase(user_db[i])) {
                System.out.println("valid");
                break;
            }
        }
    }

    void addBook() {
        String book = sc.nextLine();
        mainBook[nob] = book;
        nob++;
    }
}
