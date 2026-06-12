class Circle0{
    public void radius(){
        System.out.println("i am a radius which is essential for find Circle");
    }
}

class Cylinder0 extends Circle0{
    public void height(){
        System.out.println("i am a height which is essential for find Cylinder and " +
                           "also i am inherited from Circle class");
    }
}



public class Inheritance1 {
    public static void main(String[] args) {
        Cylinder0 cil = new Cylinder0();
        cil.radius();
        cil.height();
    }
}
