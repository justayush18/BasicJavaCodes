class Dog{
    int id;
    String name;
}
// constructor invoke its self automatically
// here is the one example

public class ConstructorInvokeSelf {
    public static void main(String[] args) {
        Dog dg = new Dog();
        System.out.println(dg.name);
        System.out.println(dg.id);
    }
}
