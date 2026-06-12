abstract class Mouse{
    abstract void greet();
}

class LenovoMouse extends Mouse{
    @Override
    void greet(){
        System.out.println("i am lenovo's mouse");
    }
}

class DellMouse extends Mouse{
    @Override
    void greet(){
        System.out.println("i am a dell's mouse");
    }
}

 abstract class AsusMouse{
    void Keo(){
        System.out.println("keo of ausu mouse");
    }
}

public class AbstractClassFirst {
    public static void main(String[] args) {
       // Mouse m = new Mouse (); - this will throw an error
        LenovoMouse lm = new LenovoMouse();
        lm.greet();
        DellMouse dm = new DellMouse();
        dm.greet();
        //AsusMouse am = new AsusMouse(); - this will throw an error
    }
}