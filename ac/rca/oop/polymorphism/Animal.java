package ac.rca.oop.polymorphism;

// Parent Class
class Animal {
    public void makeSound() {
        System.out.println("The animal makes a sound");
    }
}

// Child Class (Subclass) overriding the parent method
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof! Woof!");
    }
}