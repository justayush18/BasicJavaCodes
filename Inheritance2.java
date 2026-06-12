// V = l × b × h
// A = 2(lb + bh + hl)

class Rectangle2{
    public void findRec(){
        System.out.println("to find Rectangle");
    }
}

class Cuboid extends Rectangle2{
    public void findCuboid(){
        System.out.println("to find Cuboid");
    }

}
public class Inheritance2 {
    public static void main(String[] args) {
        Cuboid cu = new Cuboid();
        cu.findRec();
        cu.findCuboid();
    }
}
