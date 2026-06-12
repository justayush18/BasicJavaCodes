class Monkey{
    public void bite(){
        System.out.println("monkey will bite");
    }

    public void jump(){
        System.out.println("monkey wil jump");
    }
}

interface BasicAnimal{
    public void eat();
    public void sleep();


}

class Human extends Monkey implements BasicAnimal{
    void speak(){
        System.out.println("human will speak");
    }

    public void eat(){
        System.out.println("human will eat");
    }
    public void sleep(){
        System.out.println("human will sleep");
    }

}

public class AbstractClassAndMethod3And5 {
    public static void main(String[] args) {
        BasicAnimal ba = new Human();
        ba.eat();
        ba.sleep();

        Monkey m = new Human();
        m.bite();
        m.jump();

        Human h = new Human();
        h.speak();
    }
}
