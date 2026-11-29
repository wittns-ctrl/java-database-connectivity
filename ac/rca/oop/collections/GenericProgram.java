package ac.rca.oop.collections;
import java.util.*;

public class GenericProgram {
    public static void main(String[] args){
        Point p1 = new Point(20, 30);
        Point p2 = new Point(30.12, 25.255);
        System.out.println(" p1 is " +p1 +" and p2 is "+ p2);

    Point<Integer> p3 = new Point<Integer>(20, 30);
    Point<Double> p4 = new Point<Double>(20.5, 30.5);
    Point<String> p5 = new Point<String>("Remera","Kibungo");

    List<Integer> nums = new ArrayList<Integer>();
    nums.add(100);
    nums.add(200);
    nums.add(300);
    nums.add(400);
    nums.add(500);

    for(int i:nums){
         System.out.println(i);
    }
    List<String> districts = new Stack<String>();
    districts.add("Kicukiro");
    districts.add("Gasabo");
    districts.add("Nyarugenge");
    districts.add("Musanze");
    districts.add("Nyabihu");
        System.out.println(districts.getLast());
        for(int i = districts.size() -1; i>= 0; i--){
            System.out.println(districts.get(i));
        }
    Set <String> ds = new TreeSet();
        ds.add("Gasabo");
        ds.add("Nyarugenge");
        ds.add("Kicukiro");
        ds.add("Nyabihu");
        ds.add("Gasabo");
        ds.add("Bugesera");
        System.out.println("Printing districts in TreeSet: ");
        for(String s:ds){
            System.out.println(s);
        }


}
}
