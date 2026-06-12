import java.util.HashSet;

public class Hashset {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        hs.add(5);
        //hs.add(5); -- it wont consider duplicate element
        System.out.println(hs);
    }
}
