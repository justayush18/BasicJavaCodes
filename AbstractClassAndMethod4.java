abstract class TelePhone{
    void ring(){
        System.out.println("phone is ringing...");
    }

    void lift(){
        System.out.println("Phone have to Lift...");
    }

    void disconnect(){
        System.out.println("oops Phone is Disconnect...");
    }
}

class SmartTelePhone extends TelePhone{}

public class AbstractClassAndMethod4 {
    public static void main(String[] args) {
        TelePhone tp = new SmartTelePhone();
        tp.ring();
        tp.lift();
        tp.disconnect();
    }
}
