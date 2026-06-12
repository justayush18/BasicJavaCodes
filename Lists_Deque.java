import java.util.ArrayList;
// i will consider this for LinkList and ArrayDeque
public class Lists_Deque {
    public static void main(String[] args) {
        ArrayList <Integer> a = new ArrayList<>();
        ArrayList <Integer> a2 = new ArrayList<>();
        //a.add(0,0); // can be done we did addFirst method for that
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        a.addFirst(0);
        a.addLast(6);
        a2.add(7);
        a2.add(8);
        a2.add(9);
        a2.add(10);
        a.addAll(a2);
        // a.clear(); // clear whole list
//        for(int i = 0; i < a.size(); i++){
//            System.out.println(a.get(i));
//        }

        // System.out.println(a.contains(5)); // -- true
        //System.out.println(a.getFirst()); -- print first element
        //System.out.println(a.getLast()); -- print last element
        //System.out.println(a.indexOf(8)); -- index of the element
        //System.out.println(a.lastIndexOf(5)); -- it will represent the last index of the element
        //System.out.println(a.size()); -- total size of AList
       // a.set(0,10); -- replace the which has set to the index num of
        //System.out.println(a.getFirst()); -- and this print the first and also prit that change one because i set that on first

        }
}