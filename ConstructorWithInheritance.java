class Parent{
    Parent(){
        System.out.println("i am a base constructor");
    }
    Parent(int x){
        System.out.println("base overload constructor value is : " + x);
    }
}

class Child extends Parent{
    Child(){
        //super(5);
        System.out.println("i am a Child Constructor");
    }
    Child(int x, int y){
        super(x);
        System.out.println("i am a Child overload Constructor value is : " + y);
    }
}
class GrandChild extends Child{

//    GrandChild(){
//        System.out.println("iam a GranChild Constructor");
//    }

    GrandChild(int x, int y, int z){
        super(x, y);
        System.out.println("iam a GranChild overload Constructor : " + z);
    }
}


public class ConstructorWithInheritance {
    public static void main(String[] args) {
        //Parent b = new Parent();
        //Child c = new Child(9,4);
        GrandChild g = new GrandChild(1,2,3);
    }
}
