package ac.rca.oop.encapsulation;

public class Program {

    public static int value = 10;
    public int value2 = 10;

    public int addition(int a, int b){
        return a+value;
    }
    public static int addition(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String[] args){
        System.out.println(value);
        System.out.println(addition(10, 20, 30));

        Program pr1 = new Program();
        System.out.println(pr1.addition(10, 20));
        System.out.println(pr1.value2);
    }

//    public static void main(String[] args) {
//        Laptop Laptop1 = new Laptop();
//
//        Laptop1.setManufacturer("HP");
//        Laptop1.setSerialNumber(2132435465);
//        Laptop1.setManufacturedYear(2025);
//        Laptop1.setModel("EliteBook Bang & Olufsen");
//
//        System.out.print(Laptop1.toString());
//
//        Laptop Laptop2 = new Laptop();
//
//        Laptop2.setManufacturer("Apple");
//        Laptop2.setSerialNumber(49988776);
//        Laptop2.setManufacturedYear(2023);
//        Laptop2.setModel("MacBook Air");
//
//        System.out.print(Laptop2.toString());
//
//        Student S1 = new Student("Achille", "ISHYA RUGEMA", "ishyarugemachille4@gmail.com", 67, "RCA", "SPE", "L4");
//        System.out.print(S1.toString());
//
//        Object SNigga = new Student("Achille", "ISHYA", "achille@mail.com", 15, "RCA","SPE", "L4");
//    }
}