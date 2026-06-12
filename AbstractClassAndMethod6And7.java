interface Remote{
    void switchOn();
    void switchOff();
    void changeChannel();
}
interface SmartRemote extends Remote{
    void wirelessOn();
    void wirelessOff();
    void tapToSpeak();
}

class TV implements SmartRemote, Remote{

    @Override
    public void switchOn() {
        System.out.println("turn on TV");
    }

    @Override
    public void changeChannel() {
        System.out.println("change the channel for new program");
    }

    @Override
    public void switchOff() {
        System.out.println("turn off TV");
    }

    @Override
    public void wirelessOn() {
        System.out.println("wireless on");
    }

    @Override
    public void tapToSpeak() {
        System.out.println("speak to change the channel");
    }

    @Override
    public void wirelessOff() {
        System.out.println("wireless off");
    }

}
public class AbstractClassAndMethod6And7 {
    public static void main(String[] args) {
        TV t = new TV();
        t.switchOn();
        t.changeChannel();
        t.switchOff();
        System.out.println("\nAFTER INNOVATION\n");
        t.wirelessOn();
        t.tapToSpeak();
        t.wirelessOff();

    }
}
