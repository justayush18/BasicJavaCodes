abstract class Pen{

    public void toWrite(){
        System.out.println("write");
    }

    public void toRefill(){
        System.out.println("refill");
    }
}

class MultiColorPen extends Pen{

@Override
    public void toWrite(){
        System.out.println("this pen will write");
    }

@Override
    public void toRefill(){
        System.out.println("this will ReFill");
    }
}

public class AbstractClassAndMethod1 {
    public static void main(String[] args) {

        //Pen p = new Pen();
        // this will throw an error because you cannot create object for abstract class

        MultiColorPen mp = new MultiColorPen();
        mp.toWrite();
        mp.toRefill();
    }
}
