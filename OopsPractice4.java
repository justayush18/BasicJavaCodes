class Rectangle{
    int length, width;

    public int area(){
        return length*width;
    }

    public int parameter(){
        return 2 * (length+width);
    }
}

public class OopsPractice4 {
    public static void main(String[] args) {
        Rectangle rec = new Rectangle();
        rec.length = 33;
        rec.width = 34;
        //ans 1122 of area and ans of parameter 134
        System.out.println("Area of Rectangle is " + rec.area());
        System.out.println("Perimeter of Rectangle is " + rec.parameter());
    }
}