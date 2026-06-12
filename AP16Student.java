import java.util.Random;
import java.util.Scanner;

class Student{
    Random rd = new Random();
    public void printMark(int mark){
        float marks = mark;
        System.out.println("this was your last sem marks "+marks);
    }

    public void name(String name){
        String names = name;
        System.out.println("Hello Dear Student, \nhow are you "+names+" beta");
    }

    public void roll(){
        int roll = rd.nextInt(0,100);
        System.out.println("this is the roll number, you  have assign : " + roll);
    }
}

public class AP16Student {
    public static void main(String[] args) {
        Student st = new Student();
        Scanner sc = new Scanner(System.in);
         st.name("ayush");
         st.printMark(89);
         st.roll();
    }
}

