package ac.rca.oop.polymorphism;

class A {
    int x = 10;

    void sayHello(){
        System.out.println("This is A");
    }
}

class B extends A {
    int x = 20;
    void sayHello(){
        System.out.println("This is B");
    }
}

public class Happy {
    public static void main(String[] args){
        A a = new B();
        System.out.println(a.x);
        a.sayHello();
    }
}
