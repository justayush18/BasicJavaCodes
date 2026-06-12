class Circle2{

    int radius;

    public double area(int radius){
        this.radius = radius;
        return Math.PI*(radius)*(radius);
    }
}

class Cylinder2 extends Circle2{
    int height;
    public double volume(int height){
        this.height = height;
        return (Math.PI)*(radius)*(radius)*(height);
    }
}

public class Inheritance3 {
    public static void main(String[] args) {
        Cylinder2 cil = new Cylinder2();
        System.out.println("to found circle " + cil.area(12));
        System.out.println("to found cylinder "+ cil.volume(4));
    }
}
