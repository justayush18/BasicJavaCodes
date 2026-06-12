interface Keyboard{
    void keyBoardColor();
    void keyType();
    void keyTypeColor();
}

class ANT_Esports implements Keyboard {

   public void keyTypeColor(){
       System.out.println("this has Red Switch Mechanical keys");

   }
    public void keyType(){
        System.out.println("this key board has mechanical keys");
    }
    public void keyBoardColor(){
        System.out.println("this key board has black color");

    }
}



public class InterfaceFirst {
    public static void main(String[] args) {
        ANT_Esports ant = new ANT_Esports();
        ant.keyTypeColor();
        ant.keyType();
        ant.keyBoardColor();
    }
}
