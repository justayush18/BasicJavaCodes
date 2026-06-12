class FountainPen extends Pen{
    public void changeTheNib(){
        System.out.println("to change the nib");
    }
}

public class AbstractClassAndMethod2 {
    public static void main(String[] args) {
        FountainPen fp = new FountainPen();
        fp.toRefill();
        fp.changeTheNib();
        fp.toWrite();

    }
}
