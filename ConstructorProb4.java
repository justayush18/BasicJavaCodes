class Sphere {
    double radius;

    public void setRadius(double radius1){
        radius = radius1;
    }

    public double getRadius(){
        return radius;
    }
    //4πr2
    public double surfaceArea(){
        double surface = 4*(Math.PI)*radius*radius; // 1809.55737
        return surface;
    }

    // 4/3 pi *r*r*r
    public double volume(){
        double vol = (double) 4/3 * (Math.PI)*radius*radius*radius; // 7238.22947
        return vol;
    }
}

public class ConstructorProb4 {
    public static void main(String[] args) {
        Sphere sp = new Sphere();
        sp.setRadius(12);
        System.out.println(sp.getRadius());
        System.out.println(sp.surfaceArea());
        System.out.println(sp.volume());
    }
}
