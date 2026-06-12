class Square{
    int side;

    public int parameter(){
        return 4*side;
    }

    public int area(){
        return side*side;
    }
}

public class OopsPractice3 {
    public static void main(String[] args) {

        Square sq = new Square();
        sq.side = 6;
        System.out.println("Area of Square is " + sq.area());
        System.out.println("Perimeter of Square is " + sq.parameter());
    }
}
