class Cylinder{
    private int  height, radius;


    public void setHeight(int height1){
        height = height1;
    }

    public int getHeight(){
        return height;
    }

    public void setRadius(int radius1){
        radius = radius1;
    }

    public int getRadius (){
        return radius;
    }
}



public class GetterSetter {
    public static void main(String[] args) {
        Cylinder obj = new Cylinder();

        obj.setHeight(12);
        obj.setRadius(116);

        System.out.println("value of Cylinders's Height is : " + obj.getHeight());
        System.out.println("value of Cylinder's Radius is : " + obj.getRadius());
        
    }
}
