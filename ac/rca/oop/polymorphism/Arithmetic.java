package ac.rca.oop.polymorphism;

/**
 * overloading a method
 */
public class Arithmetic {
    public int addition() {
        return 10 + 20;
    }

    public int addition(int b) {
        return b;
    }

    public double addition(int a, int b) {
        return a + b;
    }

    public double addition(double a, double b) {
        return a + b;
    }

    public double addition(double a) {
        return a;
    }

    public double addition(long a, long b) {
        return a - b;
    }

    public int addition(int a, int b, int c) {
        return a * b * c;
    }

    public int addition(int a, double b) {
        return a;
    }
}