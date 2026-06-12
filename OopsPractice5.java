// Create a class Tommy Vercetti for Rockstar Games
//capable of hitting (print hitting.), running, firing

class ViceCity {
    public void fire(){
        System.out.println("Enemy is Firing on you");
    }

    public void hit(){
        System.out.println("You have to hit on enemy");
    }

    public void run(){
        System.out.println("Enemy is Running Away from you");
    }

}

public class OopsPractice5 {
    public static void main(String[] args) {

        ViceCity vc = new ViceCity();

        vc.fire();
        vc.hit();
        vc.run();
    }
}
