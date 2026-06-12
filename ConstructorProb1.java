class Cylinder1{
    private float  height, radius;


    public void setHeight(float height1){
        height = height1;
    }

    public float getHeight(){
        return height;
    }

    public void setRadius(float radius1){
        radius = radius1;
    }

    public float getRadius (){
        return radius;
    }
    // 2πrh+2πr(2)(square)
    public double area(){
        double res = (2)*(Math.PI)*(radius)*(height) +
                (2)*(Math.PI)*(radius)*(radius);
        return res;
    }
    // πr2h
    public double volume(){
        double volres = (Math.PI)*(radius)*(radius)*(height);
        return volres;
    }
}



public class ConstructorProb1 {
    public static void main(String[] args) {
        Cylinder1 obj = new Cylinder1();

        obj.setHeight(12.0f);
        obj.setRadius(12.0f);

        //System.out.println(obj.getHeight());
        //System.out.println(obj.getRadius());

        System.out.println(obj.area());
        System.out.println(obj.volume());
        //Math.PI for printing PI full value
    }
}
