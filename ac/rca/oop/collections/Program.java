package ac.rca.oop.collections;

import ac.rca.oop.io.Student;

import java.util.*;

public class Program {
    public static void main(String[] args){

        List elements = new ArrayList();
        elements.add(100);
        elements.add("Hello");
        elements.add(100);
        elements.add("World");
        elements.add(new Date());
        System.out.println(elements.size());
       int number = (Integer)elements.get(0);
        String name = (String)elements.get(1);
        Date d = (Date)elements.get(4);

        System.out.println(number + " " +name+ " " +d);

        Set elts = new HashSet();
        elts.add(100);
        elts.add("Hello");
        elts.add(100);
        elts.add("World");
        elts.add(new Date());
        System.out.println(elts.size());
        for(Object o:elts){
            System.out.println(o);
        }

        List districts = new ArrayList();
        districts.add("Gasabo");
        districts.add("Nyarugenge");
        districts.add("Kicukiro");
        districts.add("Nyabihu");
        districts.add("Gasabo");
        System.out.println(districts.size());

        Set ds = new HashSet();
        ds.add("Gasabo");
        ds.add("Nyarugenge");
        ds.add("Kicukiro");
        ds.add("Nyabihu");
        ds.add("Gasabo");
        System.out.println(districts.size());




//        Student[] students = new Student[4];
//        students[0] = new Student(101 , "Mary", "Mahoro", 12);
//        students[1] = new Student(101 , "Mary", "Mahoro", 12);
//        students[2] = new Student(101 , "Mary", "Mahoro", 12);
//        students[3] = new Student(101 , "Mary", "Mahoro", 12);
//        for (int i = 0; i < students.length; i++){
//            System.out.println(students[i]);
//        }
//        List<Student> sts =new ArrayList<Student>();
//        sts.add(new Student(1, "aa", "aa", 1));
//        for(Student s:sts){
//            System.out.println(s);
//        }
    }
}
