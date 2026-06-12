// V = l × b × h
// A = 2(lb + bh + hl)

class Rectangle3{
    int length;
    int breadth;
    int height;

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getBreadth() {
        return breadth;
    }

    public void setBreadth(int breadth) {
        this.breadth = breadth;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public double findVolume(){
        return length*breadth*height;
    }
}

class Cuboid3 extends Rectangle3{
    public double findArea(){
        return 2*((length*breadth) + (breadth*height) + (height*length));
    }

}
public class Inheritance4 {
    public static void main(String[] args) {
        Cuboid3 cu = new Cuboid3();

        cu.setBreadth(4);
        System.out.println("Breadth : " +cu.getBreadth());
        cu.setHeight(34);
        System.out.println("Height : " +cu.getHeight());
        cu.setLength(12);
        System.out.println("Length : " +cu.getLength());

        System.out.println("to find Volume of Rectangle is " +cu.findVolume());
        System.out.println("to find Area of Cuboid is " +cu.findArea());
    }
}
