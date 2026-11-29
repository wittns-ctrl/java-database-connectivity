package ac.rca.oop.encapsulation;

public class Program2 {
    public static void main(String[] args){
        char c= 200;
        char c1 = 'A';
        short x = 533;
        int myScore = 10;
        Integer myScore2=20;
        double d1 = 20;
        Double d2 = 54.0;
        short fgh = (short)myScore;
        String name1 = new String("BADMAN");
        String name2 = new String("BADMAN");
        String s2 = new String ("eyochat");
        String s4 = name2;
        System.out.println(myScore2.hashCode());
        System.out.println((name1 == name2));
        System.out.println(name1.equals(name2));
    }
}

