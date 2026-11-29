package ac.rca.oop.collections.revision;
import java.util.*;

public class RawCollection {
    public static void main(String[] args){
        ArrayList list = new ArrayList();
        list.add("Hello");
        list.add(12345);
        list.add(67);

        String s = (String) list.get(0);
        int n = (Integer) list.get(1);
//        String str = (String) list.get(2);

    }
}
