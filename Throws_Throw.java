class NegativeValue extends Exception {

    float r = -6;
    public String getMessage() {
        return "this is unacceptable, you can't Enter Negative value for Radius";
    }

    public double area() throws NegativeValue{
        if (r < 0) {
                throw new NegativeValue();
        }
        return Math.PI*r*r;
    }
}

public class Throws_Throw {

    public static void main(String[] args){
        NegativeValue s = new NegativeValue();
        try{
            s.area();
        }
        catch(NegativeValue e){
            System.out.println(e);
        }
    }
}

