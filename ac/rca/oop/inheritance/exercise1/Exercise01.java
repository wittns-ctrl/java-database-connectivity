package ac.rca.oop.inheritance.exercise1;

public class Exercise01 {
    public static void main(String[] args) {
        A a = new A();
        B b = new B();

        a.hello();   // Hello from A
        b.hello();   // Hello from A (inherited)
    }
}