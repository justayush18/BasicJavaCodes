import java.util.Random;
import java.util.Scanner;

class Game{
    int ComputerInput, MyInput, noOfGuesses;

    Game(){
        System.out.println("Guess The Number Which Match With Computer Guess Number");
        Random rnd = new Random();
        ComputerInput = rnd.nextInt(1, 100);
        //System.out.println(ComputerInput);
    }

    void UserInput() {
        Scanner sc = new Scanner(System.in);
        MyInput = sc.nextInt();
        //System.out.println(MyInput);
    }

    boolean isCorrectNumber(){
        noOfGuesses++;
        if( MyInput == ComputerInput){
            System.out.printf("Hurray! You Guessed The Right Number \n" +
                    "And Computer Number was " + ComputerInput
                    + " And You guessed this in " + noOfGuesses + " Attempts \n");
            return true;
        }
        else if(MyInput < ComputerInput){
            System.out.println("Too Low");
        }
        else if(MyInput > ComputerInput){
            System.out.println("Too Big");
        }
        return false;
    }
}



public class GuessNumber {
    public static void main(String[] args) {
        Game gm = new Game();
        boolean b = false;
        while(!b){
            gm.UserInput();
            b = gm.isCorrectNumber();
            System.out.println(b);
        }
    }
}






