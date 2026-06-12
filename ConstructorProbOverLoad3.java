//class RectangleWithOverLoad{
//private int len, wid;
//
//public void setLength(int len){
//    this.len = len;
//}
//
//public int getLen(){
//    return len;
//}
//
//public void setWidth(int wid){
//    this.wid = wid;
//}
//
//public int getWid(){
//    return wid;
//}
//
//RectangleWithOverLoad(){
//    System.out.println("welcome to my code for Rectangle Formulas ");
//}
//
//RectangleWithOverLoad(int len, int wid){
//    this.len = len;
//    this.wid = wid;
//    int area = len*wid;
//    int perimeter = 2 * (len+wid);
//
//    System.out.println(area);
//    System.out.println(perimeter);
//}
//
//}
//

// Alternative Rectangle constructor overload
class Alterntive{
    private int length, width;

    Alterntive() {
        this.length = 4;
        this.width = 5;
        int area = length*width;
        int perimeter = 2*(length+width);

        System.out.println(area);
        System.out.println(perimeter);
    }

    Alterntive(int length, int width){
        this.length = length;
        this.width  = width;
        int area = length*width;
        int perimeter = 2*(length+width);
        System.out.println(area);
        System.out.println(perimeter);
    }

}

public class ConstructorProbOverLoad3 {
    public static void main(String[] args) {
        Alterntive alt = new Alterntive(40, 50);
        //RectangleWithOverLoad rec = new RectangleWithOverLoad(33, 34);
    }
}
