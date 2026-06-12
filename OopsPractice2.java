class Mobile{
    public void ring(){
        System.out.println("Mobile is ringing");
    }
    public void vibrate(){
        System.out.println("Phone is on Vibrate Mode");
    }
    public void charge(){
        System.out.println("Your Mobile is on VOOC Charging Mode");
    }
}

public class OopsPractice2 {
    public static void main(String[] args) {
        Mobile SamSung = new Mobile();

        SamSung.ring();
        SamSung.vibrate();
        SamSung.charge();


    }
}
