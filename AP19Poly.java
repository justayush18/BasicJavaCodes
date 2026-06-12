public class AP19Poly {
    static double area(double radius){
        double pi = Math.PI;
        return pi*radius*radius;
    }

    static double area(double len, double wid){
        return len*wid;
    }
    public static void main(String[] args) {
        System.out.println(area(12));
        System.out.println(area(12.12, 14.14));

    }
}
