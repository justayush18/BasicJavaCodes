class Circle{
    float radius;
    public float area(){
        return 3.14f*(radius)*(radius);
    }
    public float diameter(){
        return 2*radius;
    }
}


public class OopsPractice6 {
    public static void main(String[] args) {
         Circle cr = new Circle();
         cr.radius = 2.0f;
        System.out.println(cr.area()); // 12.56637
        System.out.println(cr.diameter()); // 4
    }
}
